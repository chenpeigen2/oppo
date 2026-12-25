package com.android.systemui.statusbar.notification.data.model;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.data.repository.AnimationState;
import com.android.systemui.statusbar.notification.data.repository.SummarizationAnimationRepository;
import com.android.systemui.statusbar.notification.domain.interactor.SummarizationInteractor;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SummarizationIconViewModel {
    private final Flow animationReadyEntryKeys;
    private final SummarizationInteractor interactor;
    private final SummarizationAnimationRepository repository;
    private final String TAG = "SummIconViewModel";
    public final boolean DEBUG = Log.isLoggable("SummIconViewModel", 3);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnimationState.values().length];
            try {
                AnimationState animationState = AnimationState.NEEDS_ANIMATION;
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                AnimationState animationState2 = AnimationState.NEEDS_ANIMATION;
                iArr[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SummarizationIconViewModel(SummarizationAnimationRepository summarizationAnimationRepository, SummarizationInteractor summarizationInteractor) {
        this.repository = summarizationAnimationRepository;
        this.interactor = summarizationInteractor;
        this.animationReadyEntryKeys = summarizationInteractor.getAnimationReadyEntryKeys();
    }

    public final Flow getAnimationReadyEntryKeys() {
        return this.animationReadyEntryKeys;
    }

    public final boolean getDEBUG() {
        return this.DEBUG;
    }

    public final SummarizationInteractor getInteractor() {
        return this.interactor;
    }

    public final SummarizationAnimationRepository getRepository() {
        return this.repository;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void onTriggered(List<String> list) {
        for (final String str : list) {
            AnimatedVectorDrawable animatedVectorDrawable = this.repository.getDrawables().get(str);
            AnimationState animationState = this.repository.getAnimationHistory().get(str);
            int i = animationState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[animationState.ordinal()];
            boolean z = this.DEBUG;
            if (i != -1) {
                if (i != 1) {
                    if (i != 2) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return;
                    } else if (animatedVectorDrawable != null && !animatedVectorDrawable.isRunning()) {
                        animatedVectorDrawable.registerAnimationCallback(new Animatable2.AnimationCallback() { // from class: com.android.systemui.statusbar.notification.data.model.SummarizationIconViewModel$onTriggered$1$1
                            @Override // android.graphics.drawable.Animatable2.AnimationCallback
                            public final void onAnimationEnd(Drawable drawable) {
                                this.this$0.getInteractor().onTriggered(str);
                            }
                        });
                        animatedVectorDrawable.start();
                    }
                } else if (z) {
                    Log.d(this.TAG, "Unexpectedly already done");
                }
            } else if (z) {
                Fragment$5$$ExternalSyntheticOutline0.m("Missing animation state for ", str, this.TAG);
            }
        }
    }
}
