package androidx.recyclerview.widget;

import android.graphics.Color;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.contextutil.COUIContextUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class COUIRecyclerDividerManager {
    public AnonymousClass1 mAlphaTransition;
    public boolean mClearPressStateOnAnimEnd;
    public int mDividerAlpha;
    public boolean mEnablePressHideDivider;
    public int mInitialTouchY;
    public boolean mIsPress;
    public int mMaxAlpha;
    public int mPressDividerChildIndex;
    public COUIRecyclerView mRecyclerView;
    public COUISpringAnimation mSpringAnimation;
    public int mTouchSlop;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.recyclerview.widget.COUIRecyclerDividerManager$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends FloatPropertyCompat {
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final float getValue(Object obj) {
            return ((COUIRecyclerDividerManager) obj).getDividerAlpha();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final void setValue(Object obj, float f) {
            ((COUIRecyclerDividerManager) obj).setDividerAlpha(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getDividerAlpha() {
        return this.mDividerAlpha;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDividerAlpha(float f) {
        this.mDividerAlpha = (int) f;
        COUIRecyclerView cOUIRecyclerView = this.mRecyclerView;
        if (this.mPressDividerChildIndex != -1) {
            for (int i = 0; i < cOUIRecyclerView.getItemDecorationCount(); i++) {
                RecyclerView.ItemDecoration itemDecorationAt = cOUIRecyclerView.getItemDecorationAt(i);
                if (itemDecorationAt instanceof COUIRecyclerView.COUIDividerItemDecoration) {
                    COUIRecyclerView.COUIDividerItemDecoration cOUIDividerItemDecoration = (COUIRecyclerView.COUIDividerItemDecoration) itemDecorationAt;
                    cOUIDividerItemDecoration.setPressDividerPos(this.mPressDividerChildIndex);
                    cOUIDividerItemDecoration.setPressDividerAlpha(this.mDividerAlpha);
                    cOUIRecyclerView.invalidate();
                }
            }
        }
    }

    public final void clearPressDividerState() {
        COUIRecyclerView cOUIRecyclerView = this.mRecyclerView;
        this.mPressDividerChildIndex = -1;
        for (int i = 0; i < cOUIRecyclerView.getItemDecorationCount(); i++) {
            RecyclerView.ItemDecoration itemDecorationAt = cOUIRecyclerView.getItemDecorationAt(i);
            if (itemDecorationAt instanceof COUIRecyclerView.COUIDividerItemDecoration) {
                COUIRecyclerView.COUIDividerItemDecoration cOUIDividerItemDecoration = (COUIRecyclerView.COUIDividerItemDecoration) itemDecorationAt;
                cOUIDividerItemDecoration.setPressDividerPos(-1);
                cOUIDividerItemDecoration.setPressDividerAlpha(this.mMaxAlpha);
                cOUIRecyclerView.invalidate();
            }
        }
    }

    public final void ensureSpringAnimation() {
        if (this.mSpringAnimation != null) {
            return;
        }
        this.mSpringAnimation = new COUISpringAnimation(this.mAlphaTransition, this);
        this.mSpringAnimation.setSpring(ChildHelper$$ExternalSyntheticOutline0.m(0.0f, 0.15f));
        COUISpringAnimation cOUISpringAnimation = this.mSpringAnimation;
        COUIRecyclerDividerManager$$ExternalSyntheticLambda1 cOUIRecyclerDividerManager$$ExternalSyntheticLambda1 = new COUIRecyclerDividerManager$$ExternalSyntheticLambda1();
        cOUIRecyclerDividerManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(cOUIRecyclerDividerManager$$ExternalSyntheticLambda1);
    }

    public final void executeDividerShowAnim() {
        this.mIsPress = false;
        if (this.mPressDividerChildIndex == -1) {
            clearPressDividerState();
            return;
        }
        ensureSpringAnimation();
        this.mClearPressStateOnAnimEnd = true;
        this.mSpringAnimation.setStartValue(this.mDividerAlpha);
        this.mSpringAnimation.animateToFinalPosition(this.mMaxAlpha);
    }

    public void setEnablePressHideDivider(boolean z) {
        this.mEnablePressHideDivider = z;
        if (z) {
            int iAlpha = Color.alpha(COUIContextUtil.getAttrColor(this.mRecyclerView.getContext(), R.attr.couiColorDivider));
            this.mMaxAlpha = iAlpha;
            this.mDividerAlpha = iAlpha;
            if (this.mAlphaTransition == null) {
                this.mAlphaTransition = new AnonymousClass1("dividerAlpha");
            }
            ensureSpringAnimation();
        }
    }
}
