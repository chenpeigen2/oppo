package com.android.compose.animation.scene;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.Easing;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.SharedElementTransformation;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TransitionBuilderImpl extends BaseTransitionBuilderImpl implements TransitionBuilder {
    private Integer cuj;
    private String cujTag;
    private UserActionDistance distance;
    private final Lazy durationMillis$delegate;
    private AnimationSpec spec;
    private final TransitionState.Transition transition;

    public TransitionBuilderImpl(TransitionState.Transition transition) {
        this.transition = transition;
        TransitionBuilderImpl$$ExternalSyntheticLambda0 transitionBuilderImpl$$ExternalSyntheticLambda0 = new TransitionBuilderImpl$$ExternalSyntheticLambda0();
        transitionBuilderImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.durationMillis$delegate = LazyKt__LazyJVMKt.lazy(transitionBuilderImpl$$ExternalSyntheticLambda0);
    }

    private final int getDurationMillis() {
        return ((Number) this.durationMillis$delegate.getValue()).intValue();
    }

    @Override // com.android.compose.animation.scene.TransitionBuilder
    public Integer getCuj() {
        return this.cuj;
    }

    @Override // com.android.compose.animation.scene.TransitionBuilder
    public String getCujTag() {
        return this.cujTag;
    }

    @Override // com.android.compose.animation.scene.BaseTransitionBuilderImpl, com.android.compose.animation.scene.BaseTransitionBuilder
    public UserActionDistance getDistance() {
        return this.distance;
    }

    @Override // com.android.compose.animation.scene.TransitionBuilder
    public AnimationSpec getSpec() {
        return this.spec;
    }

    @Override // com.android.compose.animation.scene.TransitionBuilder
    public TransitionState.Transition getTransition() {
        return this.transition;
    }

    @Override // com.android.compose.animation.scene.TransitionBuilder
    public void reversed(Function1 function1) {
        setReversed(true);
        function1.invoke(this);
        setReversed(false);
    }

    @Override // com.android.compose.animation.scene.TransitionBuilder
    public void setCuj(Integer num) {
        this.cuj = num;
    }

    @Override // com.android.compose.animation.scene.TransitionBuilder
    public void setCujTag(String str) {
        this.cujTag = str;
    }

    @Override // com.android.compose.animation.scene.BaseTransitionBuilderImpl, com.android.compose.animation.scene.BaseTransitionBuilder
    public void setDistance(UserActionDistance userActionDistance) {
        this.distance = userActionDistance;
    }

    @Override // com.android.compose.animation.scene.TransitionBuilder
    public void setSpec(AnimationSpec animationSpec) {
        this.spec = animationSpec;
    }

    @Override // com.android.compose.animation.scene.TransitionBuilder
    public void sharedElement(ElementMatcher elementMatcher, boolean z, ContentKey contentKey) {
        if (contentKey == null || contentKey.equals(getTransition().getFromContent()) || contentKey.equals(getTransition().getToContent())) {
            if (getRange() == null) {
                addTransformation(elementMatcher, new SharedElementTransformation.Factory(elementMatcher, z, contentKey));
                return;
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1("sharedElement() transformation can not be applied inside a range");
                return;
            }
        }
        String debugName = contentKey.getDebugName();
        String debugName2 = getTransition().getFromContent().getDebugName();
        Path$$ExternalSyntheticBUOutline0.m((Object) DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("elevateInContent (", debugName, ") should be either fromContent (", debugName2, ") or toContent ("), getTransition().getToContent().getDebugName(), ")"));
    }

    @Override // com.android.compose.animation.scene.TransitionBuilder
    public void timestampRange(Integer num, Integer num2, Easing easing, Function1 function1) {
        if (num != null && (num.intValue() < 0 || num.intValue() > getDurationMillis())) {
            throw new IllegalStateException(("invalid start value: startMillis=" + num + " durationMillis=" + getDurationMillis()).toString());
        }
        if (num2 == null || (num2.intValue() >= 0 && num2.intValue() <= getDurationMillis())) {
            fractionRange(num != null ? Float.valueOf(num.intValue() / getDurationMillis()) : null, num2 != null ? Float.valueOf(num2.intValue() / getDurationMillis()) : null, easing, function1);
            return;
        }
        throw new IllegalStateException(("invalid end value: endMillis=" + num + " durationMillis=" + getDurationMillis()).toString());
    }
}
