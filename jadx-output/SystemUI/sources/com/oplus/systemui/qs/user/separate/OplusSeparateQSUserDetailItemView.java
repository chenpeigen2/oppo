package com.oplus.systemui.qs.user.separate;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.UserAvatarView;
import com.android.systemui.user.data.source.UserRecord;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSeparateQSUserDetailItemView extends LinearLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQSUserDetailItemView";
    private View layout;
    private UserAvatarView mAvatar;
    private TextView mName;
    private ImageView mSelectedIcon;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusSeparateQSUserDetailItemView convertOrInflate(Context context, View view, ViewGroup viewGroup) {
            return view instanceof OplusSeparateQSUserDetailItemView ? (OplusSeparateQSUserDetailItemView) view : (OplusSeparateQSUserDetailItemView) LayoutInflater.from(context).inflate(R.layout.oplus_separate_status_bar_qs_user_detail_item, viewGroup, false);
        }
    }

    public /* synthetic */ OplusSeparateQSUserDetailItemView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public final void bind(String str, Bitmap bitmap, UserRecord userRecord) {
        TextView textView = this.mName;
        if (textView != null) {
            textView.setText(str);
        }
        UserAvatarView userAvatarView = this.mAvatar;
        if (userAvatarView != null) {
            userAvatarView.setAvatar(bitmap);
        }
        ImageView imageView = this.mSelectedIcon;
        if (imageView != null) {
            imageView.setVisibility(userRecord.isCurrent ? 0 : 8);
        }
        View view = this.layout;
        if (view != null) {
            view.setContentDescription(str);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        TextView textView = this.mName;
        if (textView != null) {
            textView.setTypeface(Typeface.DEFAULT);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TextView textView = this.mName;
        if (textView != null) {
            textView.setTypeface(Typeface.DEFAULT);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mAvatar = (UserAvatarView) findViewById(R.id.oplus_user_picture);
        this.mName = (TextView) findViewById(R.id.oplus_user_name);
        this.mSelectedIcon = (ImageView) findViewById(R.id.oplus_user_selected_icon);
        this.layout = findViewById(R.id.oplus_user_icon_container);
        TextView textView = this.mName;
        if (textView != null) {
            textView.setTypeface(Typeface.DEFAULT);
        }
    }

    public final void setAvatarEnabled(boolean z) {
        UserAvatarView userAvatarView = this.mAvatar;
        if (userAvatarView != null) {
            userAvatarView.setEnabled(z);
        }
    }

    public final void setDisabledByAdmin(boolean z) {
        TextView textView = this.mName;
        if (textView != null) {
            textView.setEnabled(!z);
        }
        UserAvatarView userAvatarView = this.mAvatar;
        if (userAvatarView != null) {
            userAvatarView.setEnabled(!z);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        TextView textView = this.mName;
        if (textView != null) {
            textView.setEnabled(z);
        }
        UserAvatarView userAvatarView = this.mAvatar;
        if (userAvatarView != null) {
            userAvatarView.setEnabled(z);
        }
    }

    public final void updateViewColor() {
        TextView textView;
        if (!QsColorUtil.isNeedDarkThemeColor(((LinearLayout) this).mContext, false) || (textView = this.mName) == null) {
            return;
        }
        textView.setTextColor(getContext().getColor(R.color.oplus_qs_quick_user_text_color_night));
    }

    public OplusSeparateQSUserDetailItemView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public OplusSeparateQSUserDetailItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public OplusSeparateQSUserDetailItemView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public final void bind(String str, Drawable drawable) {
        TextView textView = this.mName;
        if (textView != null) {
            textView.setText(str);
        }
        UserAvatarView userAvatarView = this.mAvatar;
        if (userAvatarView != null) {
            userAvatarView.setDrawable(drawable);
        }
    }
}
