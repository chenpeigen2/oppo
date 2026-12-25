package com.coe.expr.internal;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TokenType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TokenType[] $VALUES;
    public static final TokenType AMP_AMP;
    public static final TokenType ASSIGN;
    public static final TokenType BAR_BAR;
    public static final TokenType COMMA;
    public static final TokenType EOF;
    public static final TokenType EQUAL_EQUAL;
    public static final TokenType EXPONENT;
    public static final TokenType GREATER;
    public static final TokenType GREATER_EQUAL;
    public static final TokenType IDENTIFIER;
    public static final TokenType LEFT_PAREN;
    public static final TokenType LESS;
    public static final TokenType LESS_EQUAL;
    public static final TokenType MINUS;
    public static final TokenType MODULO;
    public static final TokenType NOT_EQUAL;
    public static final TokenType NUMBER;
    public static final TokenType PLUS;
    public static final TokenType RIGHT_PAREN;
    public static final TokenType SLASH;
    public static final TokenType SQUARE_ROOT;
    public static final TokenType STAR;

    static {
        TokenType tokenType = new TokenType("PLUS", 0);
        PLUS = tokenType;
        TokenType tokenType2 = new TokenType("MINUS", 1);
        MINUS = tokenType2;
        TokenType tokenType3 = new TokenType("STAR", 2);
        STAR = tokenType3;
        TokenType tokenType4 = new TokenType("SLASH", 3);
        SLASH = tokenType4;
        TokenType tokenType5 = new TokenType("MODULO", 4);
        MODULO = tokenType5;
        TokenType tokenType6 = new TokenType("EXPONENT", 5);
        EXPONENT = tokenType6;
        TokenType tokenType7 = new TokenType("SQUARE_ROOT", 6);
        SQUARE_ROOT = tokenType7;
        TokenType tokenType8 = new TokenType("ASSIGN", 7);
        ASSIGN = tokenType8;
        TokenType tokenType9 = new TokenType("EQUAL_EQUAL", 8);
        EQUAL_EQUAL = tokenType9;
        TokenType tokenType10 = new TokenType("NOT_EQUAL", 9);
        NOT_EQUAL = tokenType10;
        TokenType tokenType11 = new TokenType("GREATER", 10);
        GREATER = tokenType11;
        TokenType tokenType12 = new TokenType("GREATER_EQUAL", 11);
        GREATER_EQUAL = tokenType12;
        TokenType tokenType13 = new TokenType("LESS", 12);
        LESS = tokenType13;
        TokenType tokenType14 = new TokenType("LESS_EQUAL", 13);
        LESS_EQUAL = tokenType14;
        TokenType tokenType15 = new TokenType("BAR_BAR", 14);
        BAR_BAR = tokenType15;
        TokenType tokenType16 = new TokenType("AMP_AMP", 15);
        AMP_AMP = tokenType16;
        TokenType tokenType17 = new TokenType("COMMA", 16);
        COMMA = tokenType17;
        TokenType tokenType18 = new TokenType("LEFT_PAREN", 17);
        LEFT_PAREN = tokenType18;
        TokenType tokenType19 = new TokenType("RIGHT_PAREN", 18);
        RIGHT_PAREN = tokenType19;
        TokenType tokenType20 = new TokenType("NUMBER", 19);
        NUMBER = tokenType20;
        TokenType tokenType21 = new TokenType("IDENTIFIER", 20);
        IDENTIFIER = tokenType21;
        TokenType tokenType22 = new TokenType("EOF", 21);
        EOF = tokenType22;
        TokenType[] tokenTypeArr = {tokenType, tokenType2, tokenType3, tokenType4, tokenType5, tokenType6, tokenType7, tokenType8, tokenType9, tokenType10, tokenType11, tokenType12, tokenType13, tokenType14, tokenType15, tokenType16, tokenType17, tokenType18, tokenType19, tokenType20, tokenType21, tokenType22};
        $VALUES = tokenTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tokenTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TokenType valueOf(String str) {
        return (TokenType) Enum.valueOf(TokenType.class, str);
    }

    public static TokenType[] values() {
        return (TokenType[]) $VALUES.clone();
    }
}
