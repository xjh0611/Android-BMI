import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.ToolProvider;
import com.sun.source.util.JavacTask;

/** Parser-only check. No Android SDK linkage and no APK generation. */
public class JavaSyntaxCheck {
    public static void main(String[] args) throws Exception {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) throw new IllegalStateException("A JDK compiler module is required.");
        List<File> files = new ArrayList<>();
        try (java.util.stream.Stream<Path> paths = Files.walk(Paths.get(args[0]))) {
            paths.filter(p -> p.toString().endsWith(".java")).forEach(p -> files.add(p.toFile()));
        }
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        try (StandardJavaFileManager manager =
                     compiler.getStandardFileManager(diagnostics, null, StandardCharsets.UTF_8)) {
            JavacTask task = (JavacTask) compiler.getTask(null, manager, diagnostics,
                    Arrays.asList("-source", "8", "-target", "8", "-proc:none", "-Xlint:none"),
                    null, manager.getJavaFileObjectsFromFiles(files));
            for (Object tree : task.parse()) { }
        }
        int errors = 0;
        for (Diagnostic<? extends JavaFileObject> d : diagnostics.getDiagnostics()) {
            if (d.getKind() == Diagnostic.Kind.ERROR) {
                System.err.println(d);
                errors++;
            }
        }
        System.out.println("Parsed " + files.size() + " Java files; syntax errors = " + errors);
        if (errors != 0) System.exit(1);
    }
}
