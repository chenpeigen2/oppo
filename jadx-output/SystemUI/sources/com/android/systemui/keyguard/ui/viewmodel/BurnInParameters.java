package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$$ExternalSyntheticLambda1;
import com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BurnInParameters {
    private final Function0 minViewY;
    private final Function0 topInset;
    private final Function0 translationX;
    private final Function0 translationY;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.BurnInParameters$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass3 implements Function0 {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3(0);
        public static final AnonymousClass3 INSTANCE$1 = new AnonymousClass3(1);
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Object invoke() {
            switch (this.$r8$classId) {
            }
            return null;
        }
    }

    public /* synthetic */ BurnInParameters() {
        this(new BurnInParameters$$ExternalSyntheticLambda0(0), new BurnInParameters$$ExternalSyntheticLambda0(1), AnonymousClass3.INSTANCE, AnonymousClass3.INSTANCE$1);
    }

    public static /* synthetic */ BurnInParameters copy$default(BurnInParameters burnInParameters, KeyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0 keyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0, Function0 function0, KeyguardRootViewBinder$$ExternalSyntheticLambda1 keyguardRootViewBinder$$ExternalSyntheticLambda1, KeyguardRootViewBinder$$ExternalSyntheticLambda1 keyguardRootViewBinder$$ExternalSyntheticLambda12, int i) {
        Function0 function02 = keyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0;
        if ((i & 1) != 0) {
            function02 = burnInParameters.topInset;
        }
        if ((i & 2) != 0) {
            function0 = burnInParameters.minViewY;
        }
        Function0 function03 = keyguardRootViewBinder$$ExternalSyntheticLambda1;
        if ((i & 4) != 0) {
            function03 = burnInParameters.translationY;
        }
        Function0 function04 = keyguardRootViewBinder$$ExternalSyntheticLambda12;
        if ((i & 8) != 0) {
            function04 = burnInParameters.translationX;
        }
        return burnInParameters.copy(function02, function0, function03, function04);
    }

    public final Function0 component1() {
        return this.topInset;
    }

    public final Function0 component2() {
        return this.minViewY;
    }

    public final Function0 component3() {
        return this.translationY;
    }

    public final Function0 component4() {
        return this.translationX;
    }

    public final BurnInParameters copy(Function0 function0, Function0 function02, Function0 function03, Function0 function04) {
        return new BurnInParameters(function0, function02, function03, function04);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BurnInParameters)) {
            return false;
        }
        BurnInParameters burnInParameters = (BurnInParameters) obj;
        return Intrinsics.areEqual(this.topInset, burnInParameters.topInset) && Intrinsics.areEqual(this.minViewY, burnInParameters.minViewY) && Intrinsics.areEqual(this.translationY, burnInParameters.translationY) && Intrinsics.areEqual(this.translationX, burnInParameters.translationX);
    }

    public final Function0 getMinViewY() {
        return this.minViewY;
    }

    public final Function0 getTopInset() {
        return this.topInset;
    }

    public final Function0 getTranslationX() {
        return this.translationX;
    }

    public final Function0 getTranslationY() {
        return this.translationY;
    }

    public final int hashCode() {
        return this.translationX.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.topInset.hashCode() * 31, 31, this.minViewY), 31, this.translationY);
    }

    public String toString() {
        return "BurnInParameters(topInset=" + this.topInset + ", minViewY=" + this.minViewY + ", translationY=" + this.translationY + ", translationX=" + this.translationX + ")";
    }

    public BurnInParameters(Function0 function0, Function0 function02, Function0 function03, Function0 function04) {
        this.topInset = function0;
        this.minViewY = function02;
        this.translationY = function03;
        this.translationX = function04;
    }
}
