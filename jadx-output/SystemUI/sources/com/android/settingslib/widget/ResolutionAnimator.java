package com.android.settingslib.widget;

import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import java.time.Duration;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ResolutionAnimator {
    public static final Duration HIDE_RESOLVED_CONTENT_TRANSITION_DELAY;
    public static final Duration HIDE_RESOLVED_UI_TRANSITION_DURATION;
    private final Data data;
    private final PreferenceViewHolder preferenceViewHolder;
    private static final Companion Companion = new Companion();
    private static final LinearInterpolator linearInterpolator = new LinearInterpolator();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        private final Transition getHideResolvedContentTransition() {
            return new Fade(2).setStartDelay(ResolutionAnimator.HIDE_RESOLVED_CONTENT_TRANSITION_DELAY.toMillis()).setDuration(ResolutionAnimator.HIDE_RESOLVED_UI_TRANSITION_DURATION.toMillis());
        }

        public final AnimatedVectorDrawable getResolutionDrawable(TextView textView) {
            Drawable drawable;
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            int length = compoundDrawables.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    drawable = null;
                    break;
                }
                drawable = compoundDrawables[i];
                if (drawable != null) {
                    break;
                }
                i++;
            }
            if (drawable instanceof AnimatedVectorDrawable) {
                return (AnimatedVectorDrawable) drawable;
            }
            return null;
        }

        public final void resetBannerState(PreferenceViewHolder preferenceViewHolder) {
            Drawable[] compoundDrawables;
            View viewFindViewById = preferenceViewHolder.findViewById(R.id.banner_content);
            if (viewFindViewById == null) {
                viewFindViewById = null;
            }
            View viewFindViewById2 = preferenceViewHolder.findViewById(R.id.resolved_banner_text);
            if (!(viewFindViewById2 instanceof TextView)) {
                viewFindViewById2 = null;
            }
            TextView textView = (TextView) viewFindViewById2;
            TransitionManager.endTransitions((ViewGroup) preferenceViewHolder.itemView);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (textView == null || (compoundDrawables = textView.getCompoundDrawables()) == null) {
                return;
            }
            for (Drawable drawable : compoundDrawables) {
                AnimatedVectorDrawable animatedVectorDrawable = drawable instanceof AnimatedVectorDrawable ? (AnimatedVectorDrawable) drawable : null;
                if (animatedVectorDrawable != null) {
                    animatedVectorDrawable.stop();
                    animatedVectorDrawable.reset();
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Data {
        private final ResolutionCompletedCallback resolutionCompletedCallback;
        private final CharSequence resolutionMessage;

        public Data(CharSequence charSequence, ResolutionCompletedCallback resolutionCompletedCallback) {
            this.resolutionMessage = charSequence;
        }

        public final CharSequence component1() {
            return this.resolutionMessage;
        }

        public final ResolutionCompletedCallback component2() {
            return null;
        }

        public final Data copy(CharSequence charSequence, ResolutionCompletedCallback resolutionCompletedCallback) {
            return new Data(charSequence, resolutionCompletedCallback);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Data) && Intrinsics.areEqual(this.resolutionMessage, ((Data) obj).resolutionMessage);
        }

        public final ResolutionCompletedCallback getResolutionCompletedCallback() {
            return null;
        }

        public final CharSequence getResolutionMessage() {
            return this.resolutionMessage;
        }

        public final int hashCode() {
            this.resolutionMessage.hashCode();
            throw null;
        }

        public String toString() {
            return "Data(resolutionMessage=" + ((Object) this.resolutionMessage) + ", resolutionCompletedCallback=null)";
        }
    }

    static {
        new Fade(2).setDuration(Duration.ofMillis(333L).toMillis());
        new Fade(1).setStartDelay(Duration.ofMillis(133L).toMillis()).setDuration(Duration.ofMillis(250L).toMillis());
        HIDE_RESOLVED_CONTENT_TRANSITION_DELAY = Duration.ofMillis(400L);
        HIDE_RESOLVED_UI_TRANSITION_DURATION = Duration.ofMillis(167L);
    }

    public ResolutionAnimator(Data data, PreferenceViewHolder preferenceViewHolder) {
        this.data = data;
        this.preferenceViewHolder = preferenceViewHolder;
    }

    private final View getDefaultBannerContent() {
        View viewFindViewById = this.preferenceViewHolder.findViewById(R.id.banner_content);
        if (viewFindViewById == null) {
            return null;
        }
        return viewFindViewById;
    }

    private final TextView getResolvedTextView() {
        View viewFindViewById = this.preferenceViewHolder.findViewById(R.id.resolved_banner_text);
        if (!(viewFindViewById instanceof TextView)) {
            viewFindViewById = null;
        }
        return (TextView) viewFindViewById;
    }

    public static final void resetBannerState(PreferenceViewHolder preferenceViewHolder) {
        Companion.resetBannerState(preferenceViewHolder);
    }
}
