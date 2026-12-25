package com.oplus.systemui.qs.user;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.UserAvatarView;
import com.oplus.systemui.qs.base.util.QsColorUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusUserDetailItemView extends LinearLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public UserAvatarView mAvatar;
    public TextView mName;
    public TextView mQsDetailTag;
    public ViewStub mQsDetailTagStub;
    public View mRestrictedPadlock;

    public OplusUserDetailItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.mName.setTypeface(Typeface.DEFAULT);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mName.setTypeface(Typeface.DEFAULT);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mAvatar = (UserAvatarView) findViewById(R.id.user_picture);
        TextView textView = (TextView) findViewById(R.id.user_name);
        this.mName = textView;
        textView.setTypeface(Typeface.DEFAULT);
        this.mRestrictedPadlock = findViewById(R.id.restricted_padlock);
        this.mQsDetailTagStub = (ViewStub) findViewById(R.id.user_system_tag_stub);
    }

    public void setAdminTagEnable(boolean z) {
        TextView textView = this.mQsDetailTag;
        if (z) {
            if (textView == null) {
                this.mQsDetailTag = (TextView) this.mQsDetailTagStub.inflate();
            }
            this.mQsDetailTag.setVisibility(0);
        } else if (textView != null) {
            textView.setVisibility(4);
        }
    }

    public void setAvatarEnabled(boolean z) {
        this.mAvatar.setEnabled(z);
    }

    public void setDisabledByAdmin(boolean z) {
        this.mRestrictedPadlock.setVisibility(z ? 0 : 8);
        this.mName.setEnabled(!z);
        this.mAvatar.setEnabled(!z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.mName.setEnabled(z);
        this.mAvatar.setEnabled(z);
    }

    public final void updateViewColor() {
        if (this.mName == null || !QsColorUtil.isNeedDarkThemeColor(((LinearLayout) this).mContext, false)) {
            return;
        }
        this.mName.setTextColor(getContext().getColor(R.color.oplus_qs_quick_user_text_color_night));
    }

    public OplusUserDetailItemView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public OplusUserDetailItemView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
