package com.coe.expr.internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Token {
    private final String lexeme;
    private final Object literal;
    private final TokenType type;

    public Token(TokenType tokenType, String str, Object obj) {
        this.type = tokenType;
        this.lexeme = str;
        this.literal = obj;
    }

    public final String getLexeme() {
        return this.lexeme;
    }

    public final Object getLiteral() {
        return this.literal;
    }

    public final TokenType getType() {
        return this.type;
    }

    public String toString() {
        return this.type + ' ' + this.lexeme + ' ' + this.literal;
    }
}
