package com.coui.appcompat.searchview;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUISearchBar$$ExternalSyntheticLambda0 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ COUISearchBar f$0;

    public /* synthetic */ COUISearchBar$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) throws Resources.NotFoundException {
        int i = this.$r8$classId;
        COUISearchBar cOUISearchBar = this.f$0;
        switch (i) {
            case 0:
                float f3 = f / 1000.0f;
                if (cOUISearchBar.mSearchViewType == 0) {
                    if (cOUISearchBar.mNoShadowInNormalState) {
                        cOUISearchBar.updateDropShadow(f3);
                    }
                    if (cOUISearchBar.mNoMaterialInContent) {
                        cOUISearchBar.updateMaterial(f3);
                    }
                }
                SearchBarBackgroundView searchBarBackgroundView = cOUISearchBar.mSearchBarBackgroundView;
                float f4 = cOUISearchBar.mSearchViewBackgroundMaxWidth;
                float f5 = cOUISearchBar.mSearchViewBackgroundMinWidth;
                searchBarBackgroundView.mIsAnimating = true;
                float f6 = (f5 - f4) * f3;
                boolean zIsRtl = searchBarBackgroundView.isRtl();
                RectF rectF = searchBarBackgroundView.mDrawingBounds;
                if (zIsRtl) {
                    rectF.left = (rectF.right - f4) - f6;
                } else {
                    rectF.right = rectF.left + f4 + f6;
                }
                int i2 = searchBarBackgroundView.mAnimEditFrameMaxWidth;
                if (i2 > 0) {
                    int i3 = (int) (i2 + f6);
                    View searchEditOrAnimationLayout = searchBarBackgroundView.getSearchEditOrAnimationLayout();
                    if (searchEditOrAnimationLayout != null && i3 > 0) {
                        searchBarBackgroundView.mCurrentAnimClipWidth = i3;
                        int i4 = searchBarBackgroundView.mAnimEditFrameMinWidth;
                        if (i4 <= 0 || Math.abs(i3 - i4) >= 30) {
                            int i5 = searchBarBackgroundView.mAnimEditFrameMaxWidth;
                            if (i5 > 0) {
                                searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i5, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView.mNormalBackgroundHeight, Integer.MIN_VALUE));
                                searchEditOrAnimationLayout.getMeasuredWidth();
                                searchBarBackgroundView.layoutEditFrame(searchBarBackgroundView.mAnimEditFrameMaxWidth);
                            }
                        } else {
                            searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView.mAnimEditFrameMinWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView.mNormalBackgroundHeight, Integer.MIN_VALUE));
                            searchEditOrAnimationLayout.getMeasuredWidth();
                            searchBarBackgroundView.layoutEditFrame(searchBarBackgroundView.mAnimEditFrameMinWidth);
                        }
                        int measuredWidth = searchEditOrAnimationLayout.getMeasuredWidth();
                        int measuredHeight = searchEditOrAnimationLayout.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            boolean zIsRtl2 = searchBarBackgroundView.isRtl();
                            Rect rect = searchBarBackgroundView.mEditFrameClipRect;
                            if (zIsRtl2) {
                                rect.set(measuredWidth - i3, 0, measuredWidth, measuredHeight);
                            } else {
                                rect.set(0, 0, i3, measuredHeight);
                            }
                            searchEditOrAnimationLayout.setClipBounds(searchBarBackgroundView.mEditFrameClipRect);
                        }
                    }
                }
                if (searchBarBackgroundView.isRtl()) {
                    float width = searchBarBackgroundView.getWidth() - searchBarBackgroundView.mDrawingBounds.width();
                    if (SearchBarBackgroundView.shouldLayoutOut(searchBarBackgroundView.mInnerSecondaryButton)) {
                        searchBarBackgroundView.mInnerSecondaryButton.setX(searchBarBackgroundView.mNonInstantSearchInnerGap + width);
                        if (SearchBarBackgroundView.shouldLayoutOut(searchBarBackgroundView.mInnerPrimaryButton)) {
                            searchBarBackgroundView.mInnerPrimaryButton.setX(width + searchBarBackgroundView.mNonInstantSearchInnerGap + searchBarBackgroundView.mInnerSecondaryButton.getMeasuredWidth());
                        }
                    } else if (SearchBarBackgroundView.shouldLayoutOut(searchBarBackgroundView.mInnerPrimaryButton)) {
                        searchBarBackgroundView.mInnerPrimaryButton.setX(width + searchBarBackgroundView.mNonInstantSearchInnerGap);
                    }
                } else if (SearchBarBackgroundView.shouldLayoutOut(searchBarBackgroundView.mInnerSecondaryButton)) {
                    searchBarBackgroundView.mInnerSecondaryButton.setX((searchBarBackgroundView.mDrawingBounds.right - searchBarBackgroundView.mNonInstantSearchInnerGap) - r4.getMeasuredWidth());
                    if (SearchBarBackgroundView.shouldLayoutOut(searchBarBackgroundView.mInnerPrimaryButton)) {
                        searchBarBackgroundView.mInnerPrimaryButton.setX(((searchBarBackgroundView.mDrawingBounds.right - searchBarBackgroundView.mNonInstantSearchInnerGap) - searchBarBackgroundView.mInnerSecondaryButton.getMeasuredWidth()) - searchBarBackgroundView.mInnerPrimaryButton.getMeasuredWidth());
                    }
                } else if (SearchBarBackgroundView.shouldLayoutOut(searchBarBackgroundView.mInnerPrimaryButton)) {
                    searchBarBackgroundView.mInnerPrimaryButton.setX((searchBarBackgroundView.mDrawingBounds.right - searchBarBackgroundView.mNonInstantSearchInnerGap) - r4.getMeasuredWidth());
                }
                searchBarBackgroundView.invalidate();
                break;
            case 1:
                COUISearchBar.$r8$lambda$Fotax5wj8AO0Si1hALnYiquYOqs(cOUISearchBar, f);
                break;
            case 2:
                COUISearchBar.$r8$lambda$iOvC4MVlmzFm02sQJnQ2Qgv5Hjs(cOUISearchBar, f);
                break;
            case 3:
                String[] strArr = COUISearchBar.TYPE_NAME;
                float f7 = f / 1000.0f;
                if (cOUISearchBar.functionalButtonShouldShow()) {
                    float f8 = cOUISearchBar.mFunctionalInitScale;
                    float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, f8, f7, f8);
                    COUIMaterialStateManager.INSTANCE.getClass();
                    boolean zMaterialVersionCheck = COUIMaterialStateManager.materialVersionCheck();
                    SearchBarFunctionButton searchBarFunctionButton = cOUISearchBar.mFunctionalButton;
                    if (zMaterialVersionCheck) {
                        searchBarFunctionButton.setTranslationX((1.0f - f7) * 0.0f);
                    } else {
                        searchBarFunctionButton.setTranslationX((1.0f - f7) * cOUISearchBar.mButtonOffsetAnimationDistance);
                    }
                    cOUISearchBar.mFunctionalButton.setAlpha(f7);
                    cOUISearchBar.mFunctionalButton.setScaleX(fM);
                    cOUISearchBar.mFunctionalButton.setScaleY(fM);
                    COUISearchBar.updateBlurWithAnimationProgress(1.0f - f7, cOUISearchBar.mFunctionalButton);
                    break;
                }
                break;
            default:
                float f9 = f / 1000.0f;
                float f10 = cOUISearchBar.mOuterButtonInitScale;
                float f11 = 1.0f - f9;
                float fM2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, f10, f11, f10);
                if (COUISearchBar.shouldLayoutOut(cOUISearchBar.mOuterPrimaryButton)) {
                    cOUISearchBar.mOuterPrimaryButton.setAlpha(f11);
                    cOUISearchBar.mOuterPrimaryButton.setScaleX(fM2);
                    cOUISearchBar.mOuterPrimaryButton.setScaleY(fM2);
                    COUISearchBar.updateBlurWithAnimationProgress(f9, cOUISearchBar.mOuterPrimaryButton);
                    COUIMaterialStateManager.INSTANCE.getClass();
                    if (!COUIMaterialStateManager.materialVersionCheck()) {
                        cOUISearchBar.mOuterPrimaryButton.setTranslationX((-f9) * cOUISearchBar.mButtonOffsetAnimationDistance);
                    }
                }
                if (COUISearchBar.shouldLayoutOut(cOUISearchBar.mOuterSecondaryButton)) {
                    cOUISearchBar.mOuterSecondaryButton.setAlpha(f11);
                    cOUISearchBar.mOuterSecondaryButton.setScaleX(fM2);
                    cOUISearchBar.mOuterSecondaryButton.setScaleY(fM2);
                    COUISearchBar.updateBlurWithAnimationProgress(f9, cOUISearchBar.mOuterSecondaryButton);
                    COUIMaterialStateManager.INSTANCE.getClass();
                    if (!COUIMaterialStateManager.materialVersionCheck()) {
                        cOUISearchBar.mOuterSecondaryButton.setTranslationX((-f9) * cOUISearchBar.mButtonOffsetAnimationDistance);
                        break;
                    }
                }
                break;
        }
    }
}
