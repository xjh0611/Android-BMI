# Assignment 05 - BMI with Storage Support (MVVM)

This is the A5 project based on the submitted A4 BMI-MVVM source.

## Implemented requirements

1. SharedPreferences
   - Remembers age, gender, and height after a valid BMI submission.
   - Restores these values when MainActivity is opened again.
   - Weight is not remembered because the assignment only asks for age, gender, and height.

2. SQLite
   - Stores BMI, local date, age, gender, height, and weight.
   - `record_date` is the primary key.
   - `insertWithOnConflict(..., CONFLICT_REPLACE)` means a later calculation on the same date replaces that day's earlier result.

3. BMI trend chart
   - `HistoryActivity` shows recent BMI records.
   - `BmiTrendChartView` draws a line chart using Android Canvas.
   - The history screen also lists the records.

4. Demo data
   - The History screen has an explicit sample-data button.
   - Demo rows are marked `DEMO`; they are sample data, not real personal measurements.
   - Do not present demo data as real measurements.

## Main files

- `storage/UserPreferencesRepository.java`
- `history/BmiHistoryDbHelper.java`
- `history/BmiHistoryRepository.java`
- `history/BmiRecord.java`
- `history/HistoryViewModel.java`
- `history/BmiTrendChartView.java`
- `HistoryActivity.java`
- `res/layout/activity_history.xml`

## Security

The real API key is not hard-coded in this A5 source. The AI feature uses runtime key entry. Do not place a real API key in source code or APK.

## Build

Open this folder in Android Studio (the folder containing `settings.gradle`), wait for Gradle Sync, then:
- Build > Rebuild Project
- Run `app` on a Pixel 6 API 33 emulator or compatible device.

`BMI-Storage-MVVM.apk` at the project root is the APK copied from the uploaded A5 ZIP. To guarantee it matches any later source changes, rebuild and replace it from `app/build/outputs/apk/debug/app-debug.apk`.
