package com.coui.appcompat.passworddial.gesture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialChainParamsHolder {
    public static final PasswordDialChainParamsHolder INSTANCE = new PasswordDialChainParamsHolder();

    public final PasswordDialChainParams get() {
        return PasswordDialChainParamsExtKt.get(PasswordDialChainParams.Companion);
    }
}
