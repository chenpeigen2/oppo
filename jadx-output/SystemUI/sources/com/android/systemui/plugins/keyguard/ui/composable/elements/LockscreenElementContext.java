package com.android.systemui.plugins.keyguard.ui.composable.elements;

import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.Key;
import com.android.systemui.plugins.keyguard.VRectF;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenElementContext {
    public static final int $stable = 0;
    private final Modifier burnInAware;
    private final Modifier burnInAwareClock;
    private final Modifier nonAuthUI;
    private final Function2 onElementPositioned;

    public /* synthetic */ LockscreenElementContext(Modifier modifier, Modifier modifier2, Function2 function2, Modifier modifier3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Modifier.Companion : modifier, (i & 2) != 0 ? Modifier.Companion : modifier2, (i & 4) != 0 ? new Function2() { // from class: com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementContext.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m6381invokexXLMWQ((Key) obj, ((VRectF) obj2).m6367unboximpl());
                return Unit.INSTANCE;
            }

            /* renamed from: invoke-xXL-MWQ, reason: not valid java name */
            public final void m6381invokexXLMWQ(Key key, long j) {
            }
        } : function2, (i & 8) != 0 ? Modifier.Companion : modifier3);
    }

    public static /* synthetic */ LockscreenElementContext copy$default(LockscreenElementContext lockscreenElementContext, Modifier modifier, Modifier modifier2, Function2 function2, Modifier modifier3, int i, Object obj) {
        if ((i & 1) != 0) {
            modifier = lockscreenElementContext.burnInAware;
        }
        if ((i & 2) != 0) {
            modifier2 = lockscreenElementContext.burnInAwareClock;
        }
        if ((i & 4) != 0) {
            function2 = lockscreenElementContext.onElementPositioned;
        }
        if ((i & 8) != 0) {
            modifier3 = lockscreenElementContext.nonAuthUI;
        }
        return lockscreenElementContext.copy(modifier, modifier2, function2, modifier3);
    }

    public final Modifier component1() {
        return this.burnInAware;
    }

    public final Modifier component2() {
        return this.burnInAwareClock;
    }

    public final Function2 component3() {
        return this.onElementPositioned;
    }

    public final Modifier component4() {
        return this.nonAuthUI;
    }

    public final LockscreenElementContext copy(Modifier modifier, Modifier modifier2, Function2 function2, Modifier modifier3) {
        return new LockscreenElementContext(modifier, modifier2, function2, modifier3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LockscreenElementContext)) {
            return false;
        }
        LockscreenElementContext lockscreenElementContext = (LockscreenElementContext) obj;
        return Intrinsics.areEqual(this.burnInAware, lockscreenElementContext.burnInAware) && Intrinsics.areEqual(this.burnInAwareClock, lockscreenElementContext.burnInAwareClock) && Intrinsics.areEqual(this.onElementPositioned, lockscreenElementContext.onElementPositioned) && Intrinsics.areEqual(this.nonAuthUI, lockscreenElementContext.nonAuthUI);
    }

    public final Modifier getBurnInAware() {
        return this.burnInAware;
    }

    public final Modifier getBurnInAwareClock() {
        return this.burnInAwareClock;
    }

    public final Modifier getNonAuthUI() {
        return this.nonAuthUI;
    }

    public final Function2 getOnElementPositioned() {
        return this.onElementPositioned;
    }

    public int hashCode() {
        return this.nonAuthUI.hashCode() + ((this.onElementPositioned.hashCode() + ((this.burnInAwareClock.hashCode() + (this.burnInAware.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "LockscreenElementContext(burnInAware=" + this.burnInAware + ", burnInAwareClock=" + this.burnInAwareClock + ", onElementPositioned=" + this.onElementPositioned + ", nonAuthUI=" + this.nonAuthUI + ")";
    }

    public LockscreenElementContext(Modifier modifier, Modifier modifier2, Function2 function2, Modifier modifier3) {
        this.burnInAware = modifier;
        this.burnInAwareClock = modifier2;
        this.onElementPositioned = function2;
        this.nonAuthUI = modifier3;
    }

    public LockscreenElementContext() {
        this(null, null, null, null, 15, null);
    }
}
