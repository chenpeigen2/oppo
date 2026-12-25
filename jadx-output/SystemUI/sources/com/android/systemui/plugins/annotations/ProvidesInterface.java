package com.android.systemui.plugins.annotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes3.dex */
public @interface ProvidesInterface {
    String action() default "";

    int version();
}
