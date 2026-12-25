package androidx.compose.runtime;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class Updater<T> {
    private final Composer composer;

    /* renamed from: constructor-impl, reason: not valid java name */
    public static <T> Composer m2598constructorimpl(Composer composer) {
        return composer;
    }

    public static /* synthetic */ void getComposer$annotations() {
    }

    /* renamed from: init-impl, reason: not valid java name */
    public static final void m2600initimpl(Composer composer, Function1 function1) {
        if (composer.getInserting()) {
            Unit unit = Unit.INSTANCE;
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = new Updater$$ExternalSyntheticLambda0(0);
            updater$$ExternalSyntheticLambda0.f$0 = function1;
            VarHandle.storeStoreFence();
            composer.apply(unit, updater$$ExternalSyntheticLambda0);
        }
    }

    /* renamed from: reconcile-impl, reason: not valid java name */
    public static final void m2601reconcileimpl(Composer composer, Function1 function1) {
        Unit unit = Unit.INSTANCE;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = new Updater$$ExternalSyntheticLambda0(1);
        updater$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        composer.apply(unit, updater$$ExternalSyntheticLambda0);
    }

    /* renamed from: set-impl, reason: not valid java name */
    public static final <V> void m2602setimpl(Composer composer, V v, Function2 function2) {
        if (composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), v)) {
            composer.updateRememberedValue(v);
            composer.apply(v, function2);
        }
    }

    /* renamed from: update-impl, reason: not valid java name */
    public static final <V> void m2603updateimpl(Composer composer, V v, Function2 function2) {
        boolean inserting = composer.getInserting();
        if (inserting || !Intrinsics.areEqual(composer.rememberedValue(), v)) {
            composer.updateRememberedValue(v);
            if (inserting) {
                return;
            }
            composer.apply(v, function2);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Updater) && Intrinsics.areEqual(this.composer, ((Updater) obj).composer);
    }

    public final int hashCode() {
        return this.composer.hashCode();
    }

    public final String toString() {
        return "Updater(composer=" + this.composer + ')';
    }

    /* renamed from: init-impl, reason: not valid java name */
    public static final <V> void m2599initimpl(Composer composer, V v, Function2 function2) {
        if (composer.getInserting()) {
            composer.apply(v, function2);
        }
    }
}
