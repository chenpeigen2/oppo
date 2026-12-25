package com.android.systemui.statusbar.events.domain.interactor;

import android.view.View;
import com.android.systemui.R;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.statusbar.events.data.repository.SystemStatusEventAnimationRepository;
import com.android.systemui.statusbar.phone.fragment.StatusBarSystemEventDefaultAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SystemStatusEventAnimationInteractor {
    private final StateFlow animationState;
    private final StateFlow chipAnimateInTranslationX;
    private final StateFlow chipAnimateOutTranslationX;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor$animateStatusBarContentForChipEnter$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((View) this.receiver).setTranslationX(((Number) obj).floatValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor$animateStatusBarContentForChipEnter$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((View) this.receiver).setAlpha(((Number) obj).floatValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor$animateStatusBarContentForChipExit$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final /* synthetic */ class C16341 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((View) this.receiver).setTranslationX(((Number) obj).floatValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor$animateStatusBarContentForChipExit$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final /* synthetic */ class C16352 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((View) this.receiver).setAlpha(((Number) obj).floatValue());
            return Unit.INSTANCE;
        }
    }

    public SystemStatusEventAnimationInteractor(SystemStatusEventAnimationRepository systemStatusEventAnimationRepository, ConfigurationInteractor configurationInteractor, CoroutineScope coroutineScope) {
        Flow flowDimensionPixelSize = configurationInteractor.dimensionPixelSize(R.dimen.ongoing_appops_chip_animation_in_status_bar_translation_x);
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.chipAnimateInTranslationX = FlowKt.stateIn(flowDimensionPixelSize, coroutineScope, companion.getEagerly(), 0);
        this.chipAnimateOutTranslationX = FlowKt.stateIn(configurationInteractor.dimensionPixelSize(R.dimen.ongoing_appops_chip_animation_out_status_bar_translation_x), coroutineScope, companion.getEagerly(), 0);
        this.animationState = systemStatusEventAnimationRepository.getAnimationState();
    }

    public final void animateStatusBarContentForChipEnter(View view) {
        StatusBarSystemEventDefaultAnimator.Companion.getDefaultStatusBarAnimationForChipEnter(((Number) this.chipAnimateInTranslationX.getValue()).intValue(), new AnonymousClass1(1, view, View.class, "setTranslationX", "setTranslationX(F)V", 0), new AnonymousClass2(1, view, View.class, "setAlpha", "setAlpha(F)V", 0)).start();
    }

    public final void animateStatusBarContentForChipExit(View view) {
        view.setTranslationX(((Number) this.chipAnimateOutTranslationX.getValue()).intValue());
        StatusBarSystemEventDefaultAnimator.Companion.getDefaultStatusBarAnimationForChipExit(((Number) this.chipAnimateOutTranslationX.getValue()).intValue(), new C16341(1, view, View.class, "setTranslationX", "setTranslationX(F)V", 0), new C16352(1, view, View.class, "setAlpha", "setAlpha(F)V", 0)).start();
    }

    public final StateFlow getAnimationState() {
        return this.animationState;
    }
}
