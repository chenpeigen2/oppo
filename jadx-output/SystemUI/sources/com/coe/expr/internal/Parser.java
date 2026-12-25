package com.coe.expr.internal;

import com.coe.expr.ExpressionException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Parser {
    public int current;
    private final List<Token> tokens;

    public Parser(List<Token> list) {
        this.tokens = list;
    }

    public final Expr addition() {
        Expr exprMultiplication = multiplication();
        while (match(TokenType.PLUS, TokenType.MINUS)) {
            exprMultiplication = new BinaryExpr(exprMultiplication, previous(), multiplication());
        }
        return exprMultiplication;
    }

    public final Expr assignment() {
        Expr exprEquality = equality();
        while (match(TokenType.AMP_AMP)) {
            exprEquality = new LogicalExpr(exprEquality, previous(), equality());
        }
        while (match(TokenType.BAR_BAR)) {
            Token tokenPrevious = previous();
            Expr exprEquality2 = equality();
            while (match(TokenType.AMP_AMP)) {
                exprEquality2 = new LogicalExpr(exprEquality2, previous(), equality());
            }
            exprEquality = new LogicalExpr(exprEquality, tokenPrevious, exprEquality2);
        }
        if (!match(TokenType.ASSIGN)) {
            return exprEquality;
        }
        Expr exprAssignment = assignment();
        if (exprEquality instanceof VariableExpr) {
            return new AssignExpr(((VariableExpr) exprEquality).getName(), exprAssignment);
        }
        throw new ExpressionException("Invalid assignment target");
    }

    public final boolean check(TokenType tokenType) {
        return this.tokens.get(this.current).getType() != TokenType.EOF && this.tokens.get(this.current).getType() == tokenType;
    }

    public final Expr comparison() {
        Expr exprAddition = addition();
        while (match(TokenType.GREATER, TokenType.GREATER_EQUAL, TokenType.LESS, TokenType.LESS_EQUAL)) {
            exprAddition = new BinaryExpr(exprAddition, previous(), addition());
        }
        return exprAddition;
    }

    public final Expr equality() {
        Expr exprComparison = comparison();
        while (match(TokenType.EQUAL_EQUAL, TokenType.NOT_EQUAL)) {
            exprComparison = new BinaryExpr(exprComparison, previous(), comparison());
        }
        return exprComparison;
    }

    public final boolean match(TokenType... tokenTypeArr) {
        for (TokenType tokenType : tokenTypeArr) {
            if (check(tokenType)) {
                if (this.tokens.get(this.current).getType() != TokenType.EOF) {
                    this.current++;
                }
                previous();
                return true;
            }
        }
        return false;
    }

    public final Expr multiplication() {
        Expr exprUnary = unary();
        while (match(TokenType.STAR, TokenType.SLASH, TokenType.MODULO)) {
            exprUnary = new BinaryExpr(exprUnary, previous(), unary());
        }
        return exprUnary;
    }

    public final Expr parse() {
        Expr exprAssignment = assignment();
        if (this.tokens.get(this.current).getType() == TokenType.EOF) {
            return exprAssignment;
        }
        throw new ExpressionException("Expected end of expression, found '" + this.tokens.get(this.current).getLexeme() + '\'');
    }

    public final Token previous() {
        return this.tokens.get(this.current - 1);
    }

    public final Expr unary() {
        Expr groupingExpr;
        if (!match(TokenType.MINUS) && !match(TokenType.SQUARE_ROOT)) {
            TokenType tokenType = TokenType.IDENTIFIER;
            TokenType tokenType2 = TokenType.LEFT_PAREN;
            int i = this.current;
            if (match(tokenType) && match(tokenType2)) {
                Token token = (Token) new Pair(this.tokens.get(this.current - 2), this.tokens.get(this.current - 1)).component1();
                ArrayList arrayList = new ArrayList();
                if (!check(TokenType.RIGHT_PAREN)) {
                    do {
                        arrayList.add(assignment());
                    } while (match(TokenType.COMMA));
                }
                if (!check(TokenType.RIGHT_PAREN)) {
                    throw new ExpressionException("Expected ')' after function arguments");
                }
                if (this.tokens.get(this.current).getType() != TokenType.EOF) {
                    this.current++;
                }
                previous();
                groupingExpr = new CallExpr(token.getLexeme(), arrayList);
            } else {
                this.current = i;
                if (match(TokenType.NUMBER)) {
                    groupingExpr = new LiteralExpr((BigDecimal) previous().getLiteral());
                } else if (match(tokenType)) {
                    groupingExpr = new VariableExpr(previous());
                } else {
                    if (!match(tokenType2)) {
                        throw new ExpressionException("Expected expression after '" + previous().getLexeme() + "'.");
                    }
                    Expr exprAssignment = assignment();
                    TokenType tokenType3 = TokenType.RIGHT_PAREN;
                    String str = "Expected ')' after '" + previous().getLexeme() + "'.";
                    if (!check(tokenType3)) {
                        throw new ExpressionException(str);
                    }
                    if (this.tokens.get(this.current).getType() != TokenType.EOF) {
                        this.current++;
                    }
                    previous();
                    groupingExpr = new GroupingExpr(exprAssignment);
                }
            }
            return match(TokenType.EXPONENT) ? new BinaryExpr(groupingExpr, previous(), unary()) : groupingExpr;
        }
        return new UnaryExpr(previous(), unary());
    }
}
