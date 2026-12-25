package com.coui.appcompat.card;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIPressFeedbackJumpPreference extends COUIJumpPreference {
    private View rootView;

    public static void $r8$lambda$4XnuEZHj2MiKZll2U2Rjsor6SHw(COUIPressFeedbackJumpPreference cOUIPressFeedbackJumpPreference, COUIPressFeedbackHelper cOUIPressFeedbackHelper, MotionEvent motionEvent) {
        View view = cOUIPressFeedbackJumpPreference.rootView;
        if (view == null || !view.isEnabled()) {
            return;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            cOUIPressFeedbackHelper.executeFeedbackAnimator(true);
        } else if (action == 1 || action == 3) {
            cOUIPressFeedbackHelper.executeFeedbackAnimator(false);
        }
    }

    public /* synthetic */ COUIPressFeedbackJumpPreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? R.attr.couiJumpPreferenceStyle : i, 0);
    }

    public final View getRootView() {
        return this.rootView;
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    @SuppressLint({"ClickableViewAccessibility"})
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        View view = preferenceViewHolder.itemView;
        this.rootView = view;
        COUIPressFeedbackHelper cOUIPressFeedbackHelper = new COUIPressFeedbackHelper(view, 0);
        View view2 = this.rootView;
        if (view2 == null || !view2.isEnabled()) {
            View view3 = this.rootView;
            if (view3 != null) {
                view3.setOnTouchListener(null);
                return;
            }
            return;
        }
        View view4 = this.rootView;
        if (view4 != null) {
            COUIPressFeedbackJumpPreference$$ExternalSyntheticLambda0 cOUIPressFeedbackJumpPreference$$ExternalSyntheticLambda0 = new COUIPressFeedbackJumpPreference$$ExternalSyntheticLambda0();
            cOUIPressFeedbackJumpPreference$$ExternalSyntheticLambda0.f$0 = this;
            cOUIPressFeedbackJumpPreference$$ExternalSyntheticLambda0.f$1 = cOUIPressFeedbackHelper;
            VarHandle.storeStoreFence();
            view4.setOnTouchListener(cOUIPressFeedbackJumpPreference$$ExternalSyntheticLambda0);
        }
    }

    public final void setRootView(View view) {
        this.rootView = view;
    }

    public COUIPressFeedbackJumpPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public COUIPressFeedbackJumpPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public COUIPressFeedbackJumpPreference(Context context) {
        this(context, null, 0, 14, 0);
    }

    public COUIPressFeedbackJumpPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
