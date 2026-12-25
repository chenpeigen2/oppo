package com.android.systemui.statusbar.notification.row;

import android.annotation.Nullable;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.keyguard.AlphaOptimizedLinearLayout;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.statusbar.CrossFadeHelper;
import com.android.systemui.statusbar.TransformableView;
import com.android.systemui.statusbar.ViewTransformationHelper;
import com.android.systemui.statusbar.notification.NotificationFadeAware;
import com.android.systemui.statusbar.notification.TransformState;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.SingleLineViewPayload;
import com.oplus.systemui.notification.row.OplusNotificationRowUi;
import java.util.Objects;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class HybridNotificationView extends AlphaOptimizedLinearLayout implements TransformableView, NotificationFadeAware {
    public int mTextColor;
    public TextView mTextView;
    public TextView mTitleView;
    public final ViewTransformationHelper mTransformationHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FadeOutAndDownWithTitleTransformation extends ViewTransformationHelper.CustomTransformation {
        public final View mView;

        public FadeOutAndDownWithTitleTransformation(View view) {
            this.mView = view;
        }

        @Override // com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        public final boolean transformFrom(TransformState transformState, TransformableView transformableView, float f) {
            TransformState currentState = transformableView.getCurrentState(1);
            CrossFadeHelper.fadeIn(this.mView, f, true);
            if (currentState != null) {
                transformState.transformViewFrom(currentState, 16, null, f);
                currentState.recycle();
            }
            return true;
        }

        @Override // com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        public final boolean transformTo(TransformState transformState, TransformableView transformableView, float f) {
            TransformState currentState = transformableView.getCurrentState(1);
            CrossFadeHelper.fadeOut(this.mView, f, true);
            if (currentState != null) {
                transformState.transformViewTo(currentState, 16, null, f);
                currentState.recycle();
            }
            return true;
        }
    }

    public HybridNotificationView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mTransformationHelper = new ViewTransformationHelper();
        this.mTextColor = 1;
    }

    public static void applyTextColor(TextView textView, int i) {
        if (i != 1) {
            textView.setTextColor(i);
        }
    }

    public static int getLayoutResource(SingleLineViewPayload singleLineViewPayload) {
        Objects.checkIndex(0, 4);
        if (singleLineViewPayload != null) {
            if (singleLineViewPayload instanceof SingleLineViewPayload.ConversationData) {
                return R.layout.notification_2025_hybrid_conversation;
            }
            if (singleLineViewPayload instanceof SingleLineViewPayload.MetricPayload) {
                return R.layout.notification_2025_hybrid_metric;
            }
            if (singleLineViewPayload instanceof SingleLineViewPayload.StandardPayload) {
                return R.layout.notification_2025_hybrid;
            }
        }
        Path$$ExternalSyntheticBUOutline0.m("Unknown payload type");
        return 0;
    }

    public final void bind(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        this.mTitleView.setText(charSequence != null ? charSequence.toString() : charSequence);
        this.mTitleView.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        if (TextUtils.isEmpty(charSequence3)) {
            boolean zIsEmpty = TextUtils.isEmpty(charSequence2);
            TextView textView = this.mTextView;
            if (zIsEmpty) {
                textView.setVisibility(8);
                this.mTextView.setText((CharSequence) null);
            } else {
                textView.setVisibility(0);
                this.mTextView.setText(charSequence2.toString());
            }
            this.mTextView.setSingleLine(true);
            this.mTextView.setMaxLines(1);
        } else {
            this.mTextView.setVisibility(0);
            this.mTextView.setText(charSequence3);
            this.mTextView.setSingleLine(false);
            this.mTextView.setMaxLines(1);
        }
        requestLayout();
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public final TransformState getCurrentState(int i) {
        return this.mTransformationHelper.getCurrentState(i);
    }

    public TextView getTextView() {
        return this.mTextView;
    }

    public TextView getTitleView() {
        return this.mTitleView;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mTextColor = ((LinearLayout) this).mContext.getColor(android.R.color.primary_text_holo_light);
        this.mTitleView = (TextView) findViewById(R.id.notification_title);
        this.mTextView = (TextView) findViewById(R.id.notification_text);
        applyTextColor(this.mTitleView, this.mTextColor);
        applyTextColor(this.mTextView, this.mTextColor);
        this.mTransformationHelper.setCustomTransformation(new FadeOutAndDownWithTitleTransformation(this.mTextView), 2);
        this.mTransformationHelper.addTransformedView(1, this.mTitleView);
        this.mTransformationHelper.addTransformedView(2, this.mTextView);
        ((OplusNotificationRowUi) DependencyEx.sDependency.createNewInstance(OplusNotificationRowUi.class)).resolveHybridTextColor(((LinearLayout) this).mContext, this);
    }

    public void setNotificationFaded(boolean z) {
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public void setVisible(boolean z) {
        setVisibility(z ? 0 : 4);
        this.mTransformationHelper.setVisible(z);
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public final void transformFrom(TransformableView transformableView) {
        this.mTransformationHelper.transformFrom(transformableView);
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public final void transformTo(TransformableView transformableView, Runnable runnable) {
        this.mTransformationHelper.transformTo(transformableView, runnable);
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public final void transformFrom(TransformableView transformableView, float f) {
        this.mTransformationHelper.transformFrom(transformableView, f);
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public final void transformTo(TransformableView transformableView, float f) {
        this.mTransformationHelper.transformTo(transformableView, f);
    }

    public HybridNotificationView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HybridNotificationView(Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public HybridNotificationView(Context context) {
        this(context, null);
    }
}
