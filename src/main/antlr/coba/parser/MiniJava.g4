grammar MiniJava;

//Parser
programm
    : 'public' 'class' ID '{' klassenVariable* klassenMember* '}' EOF
    ;

klassenMember
    : mainMethode
    | methode
    ;

klassenVariable
    : ('public' 'static')? typ ID '=' ausdruck ';'
    ;

mainMethode
    : 'public' 'static' 'void' 'main' '(' 'String' '[' ']' ID ')' methodenRumpf
    ;

methode
    : ('public' 'static')? rueckgabeTyp ID '(' parameterListe? ')' methodenRumpf
    ;

methodenRumpf
    : '{' lokaleVariable* statement* '}'
    ;

lokaleVariable
    : typ ID ('=' ausdruck)? ';'
    ;

parameterListe
    : parameter (',' parameter)*
    ;

parameter
    : typ ID
    ;

block
    :'{' statement* '}'
    ;

typ: 'int' | 'double' | 'boolean' | 'String' ;
rueckgabeTyp: typ | 'void' ;

statement
    : block                                                 # blockStmt
    | 'if' '(' ausdruck ')' statement ('else' statement)?   # ifStmt
    | 'while' '(' ausdruck ')' statement                    # whileStmt
    | ID '=' ausdruck ';'                                   # zuweisungStmt
    | ID '(' argumente? ')' ';'                             # aufrufStmt
    | 'System' '.' 'out' '.' 'println' '(' ausdruck ')' ';' # printStmt
    | 'return' ausdruck? ';'                                # returnStmt
    ;

argumente
    : ausdruck (',' ausdruck)*
    ;

ausdruck
    : op=('!' | '+' | '-') ausdruck                         # unaerAusdruck
    | ausdruck op=('*' | '/' | '%') ausdruck                # mulAusdruck
    | ausdruck op=('+' | '-') ausdruck                      # addAusdruck
    | ausdruck op=('<' | '>' | '<=' | '>=') ausdruck        # vergleichAusdruck
    | ausdruck op=('==' | '!=') ausdruck                    # gleichheitAusdruck
    | ausdruck '&&' ausdruck                                # undAusdruck
    | ausdruck '||' ausdruck                                # oderAusdruck
    | '(' ausdruck ')'                                      # klammerAusdruck
    | ID '(' argumente? ')'                                 # aufrufAusdruck
    | 'Integer' '.' 'parseInt' '(' ausdruck ')'             # parseIntAusdruck
    | ID '[' INT ']'                                        # argsZugriff
    | ID                                                    # variable
    | DOUBLE                                                # doubleLiteral
    | INT                                                   # intLiteral
    | STRING                                                # stringLiteral
    | op=('true' | 'false')                                 # boolLiteral
    ;



//Lexer
ID     : [a-zA-Z_$] [a-zA-Z_$0-9]* ;                        //namen dürfen in Java nict mit zahlen begonnen
DOUBLE : [0-9]+ '.' [0-9]+ ;
INT    : [0-9]+ ;
STRING : '"' (~["\\\r\n] | '\\' .)* '"' ;                   //String beginnt mit Zeichen != " | \ | \n | \r
                                                            //oder mit einem Backslash + Zeichen
                                                            //und davon halt * -> 0 bis unendlich viele

LINE_COMMENT  : '//' ~[\r\n]*  -> skip ;                    //Token wird verworfen, damit Parser sie nie
BLOCK_COMMENT : '/*' .*? '*/'  -> skip ;                    //sieht -> skip
WS            : [ \t\r\n]+     -> skip ;                    //WhiteSpace, also Leerraum
