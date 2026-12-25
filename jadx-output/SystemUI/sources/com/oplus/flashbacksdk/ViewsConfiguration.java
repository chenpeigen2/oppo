package com.oplus.flashbacksdk;

import android.util.Base64;
import java.nio.charset.StandardCharsets;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ViewsConfiguration {
    public static final ViewsConfiguration INSTANCE = new ViewsConfiguration();
    private static final Lazy SERVICE_PKG$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.flashbacksdk.ViewsConfiguration$SERVICE_PKG$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return new String(Base64.decode("Y29tLmFuZHJvaWQuc3lzdGVtdWk=", 0), StandardCharsets.UTF_8);
        }
    });
    private static final Lazy SERVICE_ACTION$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.flashbacksdk.ViewsConfiguration$SERVICE_ACTION$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return new String(Base64.decode("b3BsdXMuaW50ZW50LmFjdGlvbi5GTEFTSF9WSUVXU19TRVJWSUNF", 0), StandardCharsets.UTF_8);
        }
    });
    private static final Lazy SERVICE_COMPONENT_NAME$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.flashbacksdk.ViewsConfiguration$SERVICE_COMPONENT_NAME$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return new String(Base64.decode("Y29tLm9wbHVzLmZsYXNoYmFjay5zZXJ2aWNlLkZsYXNoVmlld3NTZXJ2aWNl", 0), StandardCharsets.UTF_8);
        }
    });

    private ViewsConfiguration() {
    }

    public static final String getSERVICE_ACTION() {
        return (String) SERVICE_ACTION$delegate.getValue();
    }

    public static /* synthetic */ void getSERVICE_ACTION$annotations() {
    }

    public static final String getSERVICE_COMPONENT_NAME() {
        return (String) SERVICE_COMPONENT_NAME$delegate.getValue();
    }

    public static /* synthetic */ void getSERVICE_COMPONENT_NAME$annotations() {
    }

    public static final String getSERVICE_PKG() {
        return (String) SERVICE_PKG$delegate.getValue();
    }

    public static /* synthetic */ void getSERVICE_PKG$annotations() {
    }
}
