package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import com.coui.appcompat.imageview.COUIRoundImageView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class COUIPreferenceUtils {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.preference.COUIPreferenceUtils$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnTouchListener {
        public /* synthetic */ TextView val$summaryView;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            int selectionStart = this.val$summaryView.getSelectionStart();
            int selectionEnd = this.val$summaryView.getSelectionEnd();
            int offsetForPosition = this.val$summaryView.getOffsetForPosition(motionEvent.getX(), motionEvent.getY());
            boolean z = selectionStart == selectionEnd || offsetForPosition <= selectionStart || offsetForPosition >= selectionEnd;
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.val$summaryView.setPressed(false);
                    this.val$summaryView.postInvalidateDelayed(70L);
                    return false;
                }
            } else if (!z) {
                this.val$summaryView.setPressed(true);
                this.val$summaryView.invalidate();
                return false;
            }
            return false;
        }
    }

    public static void bindAssignmentView(PreferenceViewHolder preferenceViewHolder, CharSequence charSequence, int i) {
        TextView textView = (TextView) preferenceViewHolder.findViewById(R.id.assignment);
        if (textView != null) {
            if (TextUtils.isEmpty(charSequence)) {
                textView.setVisibility(8);
                return;
            }
            textView.setText(charSequence);
            textView.setVisibility(0);
            if (i != 0) {
                textView.setTextColor(i);
            }
        }
    }

    public static void bindView(PreferenceViewHolder preferenceViewHolder, Drawable drawable, CharSequence charSequence, CharSequence charSequence2, int i) {
        ImageView imageView = (ImageView) preferenceViewHolder.findViewById(R.id.coui_preference_widget_jump);
        if (imageView != null) {
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        View viewFindViewById = preferenceViewHolder.findViewById(android.R.id.icon);
        View viewFindViewById2 = preferenceViewHolder.findViewById(R.id.img_layout);
        if (viewFindViewById2 != null) {
            if (viewFindViewById != null) {
                viewFindViewById2.setVisibility(viewFindViewById.getVisibility());
            } else {
                viewFindViewById2.setVisibility(8);
            }
        }
        TextView textView = (TextView) preferenceViewHolder.findViewById(R.id.coui_statusText1);
        if (textView != null) {
            if (TextUtils.isEmpty(charSequence)) {
                textView.setVisibility(8);
            } else {
                textView.setText(charSequence);
                textView.setVisibility(0);
            }
        }
        bindAssignmentView(preferenceViewHolder, charSequence2, i);
    }

    public static void setIconStyle(PreferenceViewHolder preferenceViewHolder, Context context, int i, boolean z, int i2, boolean z2) throws Resources.NotFoundException {
        View viewFindViewById = preferenceViewHolder.findViewById(android.R.id.icon);
        if (viewFindViewById == null || !(viewFindViewById instanceof COUIRoundImageView)) {
            return;
        }
        if (z2) {
            COUIRoundImageView cOUIRoundImageView = (COUIRoundImageView) viewFindViewById;
            cOUIRoundImageView.setHasBorder(z);
            cOUIRoundImageView.setBorderRectRadius(0);
            cOUIRoundImageView.setType(i2);
            return;
        }
        COUIRoundImageView cOUIRoundImageView2 = (COUIRoundImageView) viewFindViewById;
        Drawable drawable = cOUIRoundImageView2.getDrawable();
        if (drawable != null && i == 14) {
            i = drawable.getIntrinsicHeight() / 6;
            if (i < context.getResources().getDimensionPixelOffset(R.dimen.coui_preference_icon_min_radius)) {
                i = context.getResources().getDimensionPixelOffset(R.dimen.coui_preference_icon_min_radius);
            } else if (i > context.getResources().getDimensionPixelOffset(R.dimen.coui_preference_icon_max_radius)) {
                i = context.getResources().getDimensionPixelOffset(R.dimen.coui_preference_icon_max_radius);
            }
        }
        cOUIRoundImageView2.setHasBorder(z);
        cOUIRoundImageView2.setBorderRectRadius(i);
        cOUIRoundImageView2.setType(i2);
    }

    public static void setSummaryView(Context context, PreferenceViewHolder preferenceViewHolder) {
        TextView textView = (TextView) preferenceViewHolder.findViewById(android.R.id.summary);
        if (textView != null) {
            textView.setHighlightColor(context.getResources().getColor(android.R.color.transparent));
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.val$summaryView = textView;
            VarHandle.storeStoreFence();
            textView.setOnTouchListener(anonymousClass1);
        }
    }
}
