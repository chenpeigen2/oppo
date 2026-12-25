package com.oplus.systemui.qs.base.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.oplus.systemui.qs.OplusQSBottomImpl;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusQSPageIndicator extends COUIPageIndicator {
    public final ArrayList mCallbacks;
    public boolean mUseOriginalRTL;

    public OplusQSPageIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mCallbacks = new ArrayList();
        this.mUseOriginalRTL = false;
    }

    @Override // com.coui.appcompat.indicator.COUIPageIndicator
    public final boolean isLayoutRtl() {
        if (this.mUseOriginalRTL) {
            return super.isLayoutRtl();
        }
        return false;
    }

    @Override // com.coui.appcompat.indicator.COUIPageIndicator
    public void setCurrentPosition(int i) {
        super.setCurrentPosition(i);
        this.mModel.mAccessCurrentIndex = i;
        if (isAccessibilityFocused()) {
            announceForAccessibility(getContentDescription());
        }
    }

    @Override // com.coui.appcompat.indicator.COUIPageIndicator
    public void setDotsCount(int i) throws Resources.NotFoundException {
        int dotsCount = getDotsCount();
        super.setDotsCount(i);
        if (dotsCount == 0 && i > 0) {
            setCurrentPosition(0);
        }
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "setDotsCount: ", LogUtil.TAG_QS, "OplusQSPageIndicator");
        }
        setNumPages(i);
        SeparateQSStatisicUtil.getSeparateTileInfoData().setQsTilesDotsCount(i);
        setVisibility(i <= 1 ? 4 : 0);
    }

    public void setNumPages(int i) throws Resources.NotFoundException {
        ArrayList arrayList = this.mCallbacks;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            OplusQSBottomImpl.AnonymousClass1 anonymousClass1 = (OplusQSBottomImpl.AnonymousClass1) obj;
            boolean z = i > 1;
            OplusQSBottomImpl oplusQSBottomImpl = anonymousClass1.this$0;
            if (oplusQSBottomImpl.mShowPageIndicator != z) {
                oplusQSBottomImpl.mShowPageIndicator = z;
                oplusQSBottomImpl.updateResources();
            }
        }
    }

    public void setUseOriginalRTL(boolean z) {
        this.mUseOriginalRTL = z;
    }

    public OplusQSPageIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OplusQSPageIndicator(Context context) {
        this(context, null);
    }
}
