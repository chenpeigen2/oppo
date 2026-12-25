package com.coui.appcompat.tablayout;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.ResourcesCompat;
import com.coui.appcompat.reddot.COUIHintRedDot;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUITab {
    public CharSequence mContentDesc;
    public View mCustomView;
    public Drawable mIcon;
    public COUITabLayout mParent;
    public int mPosition;
    public Object mTag;
    public CharSequence mText;
    public COUITabView mView;

    public CharSequence getContentDescription() {
        return this.mContentDesc;
    }

    public View getCustomView() {
        return this.mCustomView;
    }

    public Drawable getIcon() {
        return this.mIcon;
    }

    @Deprecated
    public int getPointMode() {
        COUITabView cOUITabView = this.mView;
        if (cOUITabView == null || cOUITabView.getHintRedDot() == null) {
            return 0;
        }
        return this.mView.getHintRedDot().getPointMode();
    }

    @Deprecated
    public int getPointNumber() {
        COUITabView cOUITabView = this.mView;
        if (cOUITabView == null || cOUITabView.getHintRedDot() == null) {
            return 0;
        }
        return this.mView.getHintRedDot().getPointNumber();
    }

    public int getPosition() {
        return this.mPosition;
    }

    public COUIHintRedDot getRedPoint() {
        COUITabView cOUITabView = this.mView;
        if (cOUITabView != null) {
            return cOUITabView.getHintRedDot();
        }
        return null;
    }

    public boolean getSelectedByClick() {
        COUITabView cOUITabView = this.mView;
        if (cOUITabView != null) {
            return cOUITabView.getSelectedByClick();
        }
        return false;
    }

    public Object getTag() {
        return this.mTag;
    }

    public CharSequence getText() {
        return this.mText;
    }

    public COUITabView getView() {
        return this.mView;
    }

    public final boolean isSelected() {
        COUITabLayout cOUITabLayout = this.mParent;
        if (cOUITabLayout != null) {
            return cOUITabLayout.getSelectedTabPosition() == this.mPosition;
        }
        Path$$ExternalSyntheticBUOutline0.m("Tab not attached to a COUITabLayout");
        return false;
    }

    public void setBold(boolean z) {
    }

    public COUITab setContentDescription(int i) {
        COUITabLayout cOUITabLayout = this.mParent;
        if (cOUITabLayout != null) {
            return setContentDescription(cOUITabLayout.getResources().getText(i));
        }
        Path$$ExternalSyntheticBUOutline0.m("Tab not attached to a COUITabLayout");
        return null;
    }

    public COUITab setCustomView(int i) {
        COUITabLayout cOUITabLayout = this.mParent;
        if (cOUITabLayout != null) {
            this.mCustomView = LayoutInflater.from(cOUITabLayout.getContext()).inflate(i, (ViewGroup) this.mParent, false);
            return this;
        }
        Path$$ExternalSyntheticBUOutline0.m("Tab not attached to a COUITabLayout");
        return null;
    }

    public COUITab setIcon(int i) {
        COUITabLayout cOUITabLayout = this.mParent;
        if (cOUITabLayout == null) {
            Path$$ExternalSyntheticBUOutline0.m("Tab not attached to a TabLayout");
            return null;
        }
        Resources resources = cOUITabLayout.getResources();
        ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
        return setIcon(resources.getDrawable(i, null));
    }

    @Deprecated
    public COUITab setPointMode(int i) {
        COUITabView cOUITabView = this.mView;
        if (cOUITabView != null && cOUITabView.getHintRedDot() != null && i != this.mView.getHintRedDot().getPointMode()) {
            this.mView.getHintRedDot().setPointMode(i);
        }
        return this;
    }

    @Deprecated
    public COUITab setPointNumber(int i) {
        COUITabView cOUITabView = this.mView;
        if (cOUITabView != null && cOUITabView.getHintRedDot() != null && i != this.mView.getHintRedDot().getPointNumber()) {
            this.mView.getHintRedDot().setPointNumber(i);
        }
        return this;
    }

    public void setPosition(int i) {
        this.mPosition = i;
    }

    public COUITab setTag(Object obj) {
        this.mTag = obj;
        return this;
    }

    public COUITab setText(int i) {
        COUITabLayout cOUITabLayout = this.mParent;
        if (cOUITabLayout != null) {
            return setText(cOUITabLayout.getResources().getText(i));
        }
        Path$$ExternalSyntheticBUOutline0.m("Tab not attached to a TabLayout");
        return null;
    }

    public COUITab setContentDescription(CharSequence charSequence) {
        this.mContentDesc = charSequence;
        COUITabView cOUITabView = this.mView;
        if (cOUITabView != null) {
            cOUITabView.update();
        }
        return this;
    }

    public COUITab setText(CharSequence charSequence) {
        this.mText = charSequence;
        COUITabView cOUITabView = this.mView;
        if (cOUITabView != null) {
            cOUITabView.update();
        }
        return this;
    }

    public COUITab setIcon(Drawable drawable) {
        this.mIcon = drawable;
        COUITabView cOUITabView = this.mView;
        if (cOUITabView != null) {
            cOUITabView.update();
        }
        return this;
    }

    public COUITab setCustomView(View view) {
        this.mCustomView = view;
        return this;
    }
}
