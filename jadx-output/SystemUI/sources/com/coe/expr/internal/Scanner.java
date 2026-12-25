package com.coe.expr.internal;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Scanner {
    public int current;
    private final MathContext mathContext;
    private final String source;
    public int start;
    private final List<Token> tokens = new ArrayList();

    public Scanner(String str, MathContext mathContext) {
        this.source = str;
        this.mathContext = mathContext;
    }

    public static boolean isDigit(char c, char c2, char c3) {
        if (isDigit(c) || c == '.') {
            return true;
        }
        if (c == 'e' || c == 'E') {
            if (isDigit(c2)) {
                return isDigit(c3) || c3 == '+' || c3 == '-';
            }
            return false;
        }
        if (c == '+' || c == '-') {
            return (c2 == 'e' || c2 == 'E') && isDigit(c3);
        }
        return false;
    }

    public final void addToken(TokenType tokenType, Object obj) {
        this.tokens.add(new Token(tokenType, this.source.substring(this.start, this.current), obj));
    }

    public final char advance() {
        String str = this.source;
        int i = this.current;
        this.current = i + 1;
        return str.charAt(i);
    }

    public final boolean match(char c) {
        if (this.current >= this.source.length() || this.source.charAt(this.current) != c) {
            return false;
        }
        this.current++;
        return true;
    }

    public final char peek() {
        if (this.current >= this.source.length()) {
            return (char) 0;
        }
        return this.source.charAt(this.current);
    }

    public final List<Token> scanTokens() {
        while (this.current < this.source.length()) {
            this.start = this.current;
            char cAdvance = advance();
            if (cAdvance != ' ' && cAdvance != '\r' && cAdvance != '\t') {
                if (cAdvance == '+') {
                    addToken(TokenType.PLUS, null);
                } else if (cAdvance == '-') {
                    addToken(TokenType.MINUS, null);
                } else if (cAdvance == '*') {
                    addToken(TokenType.STAR, null);
                } else if (cAdvance == '/') {
                    addToken(TokenType.SLASH, null);
                } else if (cAdvance == '%') {
                    addToken(TokenType.MODULO, null);
                } else if (cAdvance == '^') {
                    addToken(TokenType.EXPONENT, null);
                } else if (cAdvance == 8730) {
                    addToken(TokenType.SQUARE_ROOT, null);
                } else if (cAdvance == '=') {
                    addToken(match('=') ? TokenType.EQUAL_EQUAL : TokenType.ASSIGN, null);
                } else if (cAdvance == '!') {
                    if (!match('=')) {
                        ScannerKt.access$invalidToken(cAdvance);
                        throw null;
                    }
                    addToken(TokenType.NOT_EQUAL, null);
                } else if (cAdvance == '>') {
                    addToken(match('=') ? TokenType.GREATER_EQUAL : TokenType.GREATER, null);
                } else if (cAdvance == '<') {
                    addToken(match('=') ? TokenType.LESS_EQUAL : TokenType.LESS, null);
                } else if (cAdvance == '|') {
                    if (!match('|')) {
                        ScannerKt.access$invalidToken(cAdvance);
                        throw null;
                    }
                    addToken(TokenType.BAR_BAR, null);
                } else if (cAdvance == '&') {
                    if (!match('&')) {
                        ScannerKt.access$invalidToken(cAdvance);
                        throw null;
                    }
                    addToken(TokenType.AMP_AMP, null);
                } else if (cAdvance == ',') {
                    addToken(TokenType.COMMA, null);
                } else if (cAdvance == '(') {
                    addToken(TokenType.LEFT_PAREN, null);
                } else if (cAdvance == ')') {
                    addToken(TokenType.RIGHT_PAREN, null);
                } else if (isDigit(cAdvance)) {
                    while (isDigit(peek())) {
                        advance();
                    }
                    char cPeek = peek();
                    int i = this.current;
                    if (isDigit(cPeek, i > 0 ? this.source.charAt(i - 1) : (char) 0, this.current + 1 >= this.source.length() ? (char) 0 : this.source.charAt(this.current + 1))) {
                        advance();
                        while (true) {
                            char cPeek2 = peek();
                            int i2 = this.current;
                            if (!isDigit(cPeek2, i2 > 0 ? this.source.charAt(i2 - 1) : (char) 0, this.current + 1 >= this.source.length() ? (char) 0 : this.source.charAt(this.current + 1))) {
                                break;
                            }
                            advance();
                        }
                    }
                    addToken(TokenType.NUMBER, new BigDecimal(this.source.substring(this.start, this.current), this.mathContext));
                } else {
                    if (('a' > cAdvance || cAdvance >= '{') && (('A' > cAdvance || cAdvance >= '[') && cAdvance != '_')) {
                        ScannerKt.access$invalidToken(cAdvance);
                        throw null;
                    }
                    while (true) {
                        char cPeek3 = peek();
                        if (('a' > cPeek3 || cPeek3 >= '{') && !(('A' <= cPeek3 && cPeek3 < '[') || cPeek3 == '_' || isDigit(cPeek3))) {
                            break;
                        }
                        advance();
                    }
                    addToken(TokenType.IDENTIFIER, null);
                }
            }
        }
        this.tokens.add(new Token(TokenType.EOF, "", null));
        return this.tokens;
    }

    public static boolean isDigit(char c) {
        if (c != '.') {
            return '0' <= c && c < ':';
        }
        return true;
    }
}
