import coba.ast.Program;
import coba.parser.AstBuilder;
import coba.parser.MiniJavaParser;
import coba.parser.MiniJavaLexer;
import coba.parser.ThrowingErrorListener;
import coba.types.TypeChecker;
import coba.util.ParseError;
import coba.util.TypeError;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Set;


public class StupsCompiler {
    private static final String USAGE =
            "Usage: java StupsCompiler -compile|-liveness|-constants <Filename.java>";

    public static void main(String[] args) throws IOException {

        if(args.length != 2
                || !Set.of("-compile", "-liveness", "-constants").contains(args[0])){
            System.out.println(USAGE);
            return;
        }

        try {
            //führt args in den lexer rein
            MiniJavaLexer lexer = new MiniJavaLexer(CharStreams.fromPath(Path.of(args[1])));
            lexer.removeErrorListeners(); //entfertn Standard Listener, also die fehlermeldung
            lexer.addErrorListener(ThrowingErrorListener.INSTANCE); //hängt meinen an

            //führt vm Lexer die Tokens in den Parser
            MiniJavaParser parser = new MiniJavaParser(new CommonTokenStream(lexer));
            parser.removeErrorListeners(); //gleich wie beim Lexer
            parser.addErrorListener(ThrowingErrorListener.INSTANCE);

            MiniJavaParser.ProgrammContext tree = parser.programm();
            Program ast = (Program) new AstBuilder().visit(tree);
            new TypeChecker().check(ast);

        } catch (ParseError e) {
            System.out.println("Parse Error: " + e.getMessage());

        } catch (TypeError e) {
        System.out.println("Type Error: " + e.getMessage());
    }
    }
}
