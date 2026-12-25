package kotlin.jvm.internal;

import com.android.systemui.util.animation.ScreenOffAnimationGuardKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class PropertyReference0Impl extends PropertyReference0 {
    public PropertyReference0Impl(String str) {
        super(CallableReference.NO_RECEIVER, ScreenOffAnimationGuardKt.class, "weakContext", str, 1);
    }

    @Override // kotlin.jvm.internal.PropertyReference0, kotlin.reflect.KProperty0
    public Object get() {
        getGetter();
        throw null;
    }
}
