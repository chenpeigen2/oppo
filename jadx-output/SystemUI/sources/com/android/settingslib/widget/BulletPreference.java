package com.android.settingslib.widget;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ClickableSpan;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.core.text.method.LinkMovementMethodCompat;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.widget.preference.bullet.R;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BulletPreference extends Preference {
    private LearnMore learnMore;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LearnMore {
        private final View.OnClickListener listener;
        private final LearnMoreText text;

        public LearnMore(LearnMoreText learnMoreText, View.OnClickListener onClickListener) {
            this.text = learnMoreText;
            this.listener = onClickListener;
        }

        public final LearnMoreText component1() {
            return this.text;
        }

        public final View.OnClickListener component2() {
            return this.listener;
        }

        public final LearnMore copy(LearnMoreText learnMoreText, View.OnClickListener onClickListener) {
            return new LearnMore(learnMoreText, onClickListener);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LearnMore)) {
                return false;
            }
            LearnMore learnMore = (LearnMore) obj;
            return Intrinsics.areEqual(this.text, learnMore.text) && Intrinsics.areEqual(this.listener, learnMore.listener);
        }

        public final View.OnClickListener getListener() {
            return this.listener;
        }

        public final LearnMoreText getText() {
            return this.text;
        }

        public final int hashCode() {
            return this.listener.hashCode() + (this.text.hashCode() * 31);
        }

        public String toString() {
            return "LearnMore(text=" + this.text + ", listener=" + this.listener + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LearnMoreSpan extends ClickableSpan {
        private final View.OnClickListener listener;

        public LearnMoreSpan(View.OnClickListener onClickListener) {
            this.listener = onClickListener;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            this.listener.onClick(view);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface LearnMoreText {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class WithString implements LearnMoreText {
            private final String string;

            public WithString(String str) {
                this.string = str;
            }

            public final String getString() {
                return this.string;
            }
        }
    }

    public /* synthetic */ BulletPreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public final LearnMore getLearnMore() {
        return this.learnMore;
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.setDividerAllowedAbove(false);
        preferenceViewHolder.setDividerAllowedBelow(false);
        TextView textView = (TextView) preferenceViewHolder.findViewById(R.id.settingslib_learn_more);
        LearnMore learnMore = this.learnMore;
        if (learnMore == null) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            if (!(learnMore.getText() instanceof LearnMoreText.WithString)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            SpannableString spannableString = new SpannableString(((LearnMoreText.WithString) learnMore.getText()).getString());
            spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            spannableString.setSpan(new LearnMoreSpan(learnMore.getListener()), 0, spannableString.length(), 33);
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethodCompat.getInstance());
        }
        preferenceViewHolder.itemView.setClickable(false);
    }

    public final void setLearnMore(LearnMore learnMore) {
        this.learnMore = learnMore;
        notifyChanged();
    }

    public BulletPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public BulletPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public BulletPreference(Context context) {
        this(context, null, 0, 14, 0);
    }

    public BulletPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        setLayoutResource(R.layout.settingslib_expressive_bullet_preference);
    }
}
