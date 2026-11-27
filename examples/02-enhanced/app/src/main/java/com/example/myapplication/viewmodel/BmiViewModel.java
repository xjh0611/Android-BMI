package com.example.myapplication.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.myapplication.ai.AiRepository;
import com.example.myapplication.model.BmiCalculator;

public class BmiViewModel extends ViewModel {
    public static class BmiUiState {
        public final BmiCalculator.Result result;
        public final String error;
        private BmiUiState(BmiCalculator.Result result, String error) {
            this.result = result;
            this.error = error;
        }
        public static BmiUiState success(BmiCalculator.Result result) {
            return new BmiUiState(result, null);
        }
        public static BmiUiState failure(String error) {
            return new BmiUiState(null, error);
        }
    }

    public enum AiStatus { IDLE, LOADING, SUCCESS, ERROR }
    public static class AiUiState {
        public final AiStatus status;
        public final String message;
        public AiUiState(AiStatus status, String message) {
            this.status = status;
            this.message = message;
        }
    }

    private final BmiCalculator calculator = new BmiCalculator();
    private final AiRepository repository = new AiRepository();
    private final MutableLiveData<BmiUiState> state = new MutableLiveData<>();
    private final MutableLiveData<AiUiState> aiState =
            new MutableLiveData<>(new AiUiState(AiStatus.IDLE, ""));

    public LiveData<BmiUiState> getState() { return state; }
    public LiveData<AiUiState> getAiState() { return aiState; }

    public void calculateBMI(int age, boolean male, double heightCm, double weightKg) {
        try {
            state.setValue(BmiUiState.success(
                    calculator.calculate(age, male, heightCm, weightKg)));
        } catch (IllegalArgumentException e) {
            state.setValue(BmiUiState.failure(e.getMessage()));
        }
    }

    public void generateAdvice(String apiKey, int age, boolean male, String language) {
        BmiUiState current = state.getValue();
        if (current == null || current.result == null) return;
        AiUiState ai = aiState.getValue();
        if (ai != null && ai.status == AiStatus.LOADING) return;

        aiState.setValue(new AiUiState(AiStatus.LOADING, ""));
        repository.requestAdvice(apiKey, current.result.bmi, age, male, language,
                new AiRepository.Callback() {
                    @Override
                    public void onSuccess(String suggestion) {
                        aiState.setValue(new AiUiState(AiStatus.SUCCESS, suggestion));
                    }
                    @Override
                    public void onError(String error) {
                        aiState.setValue(new AiUiState(AiStatus.ERROR, error));
                    }
                });
    }

    @Override
    protected void onCleared() {
        repository.close();
        super.onCleared();
    }
}
