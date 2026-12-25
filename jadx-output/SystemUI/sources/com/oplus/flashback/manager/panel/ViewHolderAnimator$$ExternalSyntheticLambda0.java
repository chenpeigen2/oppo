package com.oplus.flashback.manager.panel;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.android.systemui.R;
import com.coui.appcompat.slideview.COUISlideDeleteAnimation$$ExternalSyntheticOutline0;
import com.oplus.flashback.animation.IOnAnimationEnd;
import com.oplus.flashback.manager.DisplayConfigurationManager;
import com.oplus.flashback.manager.panel.FlashBackViewAdapter;
import com.oplus.flashback.manager.panel.ViewHolderAnimator;
import com.oplus.flashback.settings.utils.SettingsUtils;
import com.oplus.flashback.utils.FlashViewUtil;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ViewHolderAnimator$$ExternalSyntheticLambda0 implements Choreographer.FrameCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ViewHolderAnimator f$0;
    public /* synthetic */ IOnAnimationEnd f$1;

    public /* synthetic */ ViewHolderAnimator$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Rect displayBounds;
        FlashViewsWindowManager flashViewsWindowManager;
        float f;
        IOnAnimationEnd iOnAnimationEnd;
        int i = this.$r8$classId;
        String str = MultiAnimViewDelegate.PROPERTY_TRANSLATION_X;
        String str2 = MultiAnimViewDelegate.PROPERTY_SCALE_Y;
        String str3 = MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y;
        switch (i) {
            case 0:
                String str4 = MultiAnimViewDelegate.PROPERTY_TRANSLATION_X;
                String str5 = MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y;
                ViewHolderAnimator viewHolderAnimator = this.f$0;
                IOnAnimationEnd iOnAnimationEnd2 = this.f$1;
                FlashBackViewAdapter flashBackViewAdapter = viewHolderAnimator.mAdapter;
                FlashViewsWindowManager flashViewsWindowManager2 = viewHolderAnimator.mManager;
                if (!DisplayConfigurationManager.isPortrait()) {
                    boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
                    boolean zIsTabletDevice = SettingsUtils.isTabletDevice();
                    boolean zIsFoldExpandMode = SettingsUtils.isFoldExpandMode(viewHolderAnimator.mContext);
                    if ((zIsFoldDevice && zIsFoldExpandMode) || zIsTabletDevice) {
                        viewHolderAnimator.expandPanelViewAnimatorForPortrait(iOnAnimationEnd2);
                        break;
                    } else if (viewHolderAnimator.isLeftArrow()) {
                        viewHolderAnimator.updatePositionWhenLandscapeLeft();
                        View view = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(0)).itemView;
                        float x = view.getX();
                        float height = view.getHeight();
                        float width = view.getWidth();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int showingViewSize = flashBackViewAdapter.getShowingViewSize();
                        ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(0)).itemView.setTranslationZ(0.005f);
                        arrayList.add(viewHolderAnimator.getArrowAnimator(flashViewsWindowManager2.getPanelState()));
                        int i2 = 1;
                        while (i2 < showingViewSize) {
                            float f2 = x;
                            FlashBackViewAdapter.FlashViewHolder flashViewHolder = (FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(Integer.valueOf(i2));
                            if (flashViewHolder == null) {
                                ViewHolderAnimator viewHolderAnimator2 = viewHolderAnimator;
                                int i3 = showingViewSize;
                                AnimatorSet animatorSet = new AnimatorSet();
                                viewHolderAnimator2.mAnimatorSet = animatorSet;
                                animatorSet.playTogether(arrayList);
                                viewHolderAnimator2.mAnimatorSet.removeAllListeners();
                                viewHolderAnimator2.mAnimatorSet.addListener(new ViewHolderAnimator.AnonymousClass6(viewHolderAnimator2, iOnAnimationEnd2, i3, arrayList2, 1));
                                viewHolderAnimator2.mAnimatorSet.start();
                                break;
                            } else {
                                View view2 = flashViewHolder.itemView;
                                int i4 = showingViewSize;
                                FlashBackViewAdapter flashBackViewAdapter2 = flashBackViewAdapter;
                                ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(viewHolderAnimator.mContext.getColor(viewHolderAnimator.getColorForLayer(i2)), viewHolderAnimator.mContext.getColor(R.color.first_card_black_layer));
                                ViewHolderAnimator viewHolderAnimator3 = viewHolderAnimator;
                                String str6 = str4;
                                String str7 = str5;
                                FlashViewsWindowManager flashViewsWindowManager3 = flashViewsWindowManager2;
                                valueAnimatorOfArgb.setDuration(400L).setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
                                ViewHolderAnimator.AnonymousClass5 anonymousClass5 = new ViewHolderAnimator.AnonymousClass5(5);
                                anonymousClass5.val$view = view2;
                                VarHandle.storeStoreFence();
                                valueAnimatorOfArgb.addUpdateListener(anonymousClass5);
                                valueAnimatorOfArgb.start();
                                float f3 = i2;
                                view2.setTranslationZ((5.0f - f3) / 1000.0f);
                                float pivotX = view2.getPivotX();
                                arrayList2.add(new ViewHolderAnimator.ExpandCollapseAnimatorView(pivotX, view2.getPivotY(), view2));
                                view2.setPivotX(pivotX + (view2.getWidth() / 2));
                                view2.setPivotY(0.0f);
                                float height2 = view2.getHeight();
                                float width2 = view2.getWidth();
                                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", 1.0f - (f3 * 0.05f), 1.0f);
                                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat);
                                float f4 = height;
                                objectAnimatorOfFloat.setDuration(400L);
                                arrayList.add(objectAnimatorOfFloat);
                                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_SCALE_X, ViewHolderAnimator.getScaleRate(width, width2, i2), 1.0f);
                                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat2);
                                float f5 = width;
                                objectAnimatorOfFloat2.setDuration(400L);
                                arrayList.add(objectAnimatorOfFloat2);
                                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_SCALE_Y, ViewHolderAnimator.getScaleRate(f4, height2, i2), 1.0f);
                                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat3);
                                objectAnimatorOfFloat3.setDuration(400L);
                                arrayList.add(objectAnimatorOfFloat3);
                                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, str7, ((f4 * f3) * 0.05f) / 2.0f, 0.0f);
                                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat4);
                                objectAnimatorOfFloat4.setDuration(400L);
                                arrayList.add(objectAnimatorOfFloat4);
                                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, str6, viewHolderAnimator3.getTranslationPathForExpand(i2, 2), 0.0f);
                                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat5);
                                objectAnimatorOfFloat5.setDuration(400L);
                                arrayList.add(objectAnimatorOfFloat5);
                                View panelArrowLayout = flashViewsWindowManager3.getPanelArrowLayout();
                                if (i2 == i4 - 1 && panelArrowLayout != null) {
                                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(panelArrowLayout, str6, ((f2 - view2.getX()) + f5) - width2, 0.0f);
                                    COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat6);
                                    objectAnimatorOfFloat6.setDuration(400L);
                                    arrayList.add(objectAnimatorOfFloat6);
                                }
                                i2++;
                                x = f2;
                                str5 = str7;
                                showingViewSize = i4;
                                flashBackViewAdapter = flashBackViewAdapter2;
                                flashViewsWindowManager2 = flashViewsWindowManager3;
                                height = f4;
                                str4 = str6;
                                viewHolderAnimator = viewHolderAnimator3;
                                width = f5;
                            }
                        }
                        ViewHolderAnimator viewHolderAnimator22 = viewHolderAnimator;
                        int i32 = showingViewSize;
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        viewHolderAnimator22.mAnimatorSet = animatorSet2;
                        animatorSet2.playTogether(arrayList);
                        viewHolderAnimator22.mAnimatorSet.removeAllListeners();
                        viewHolderAnimator22.mAnimatorSet.addListener(new ViewHolderAnimator.AnonymousClass6(viewHolderAnimator22, iOnAnimationEnd2, i32, arrayList2, 1));
                        viewHolderAnimator22.mAnimatorSet.start();
                    } else {
                        ViewHolderAnimator viewHolderAnimator4 = viewHolderAnimator;
                        String str8 = str4;
                        View panelView = flashViewsWindowManager2.getPanelView();
                        if (panelView == null || (displayBounds = FlashViewUtil.getDisplayBounds(flashViewsWindowManager2.getWindowManager())) == null) {
                            flashViewsWindowManager = flashViewsWindowManager2;
                        } else {
                            float f6 = -DisplayConfigurationManager.getAlignValue();
                            float translationY = panelView.getTranslationY();
                            LogUtils.d("ViewHolderAnimator", "updatePositionWhenLandscapeRight rect : " + displayBounds + "  X : " + f6 + " y: " + translationY);
                            flashViewsWindowManager = flashViewsWindowManager2;
                            flashViewsWindowManager.updatePanelViewPosition(f6, translationY);
                        }
                        FlashBackViewAdapter flashBackViewAdapter3 = flashBackViewAdapter;
                        View view3 = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter3.holderList.get(0)).itemView;
                        float x2 = view3.getX();
                        float height3 = view3.getHeight();
                        float width3 = view3.getWidth();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        int showingViewSize2 = flashBackViewAdapter3.getShowingViewSize();
                        ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter3.holderList.get(0)).itemView.setTranslationZ(0.005f);
                        arrayList3.add(viewHolderAnimator4.getArrowAnimator(flashViewsWindowManager.getPanelState()));
                        int i5 = 1;
                        while (i5 < showingViewSize2) {
                            FlashBackViewAdapter flashBackViewAdapter4 = flashBackViewAdapter3;
                            FlashBackViewAdapter.FlashViewHolder flashViewHolder2 = (FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter3.holderList.get(Integer.valueOf(i5));
                            if (flashViewHolder2 == null) {
                                ViewHolderAnimator viewHolderAnimator5 = viewHolderAnimator4;
                                int i6 = showingViewSize2;
                                AnimatorSet animatorSet3 = new AnimatorSet();
                                viewHolderAnimator5.mAnimatorSet = animatorSet3;
                                animatorSet3.playTogether(arrayList3);
                                viewHolderAnimator5.mAnimatorSet.removeAllListeners();
                                viewHolderAnimator5.mAnimatorSet.addListener(new ViewHolderAnimator.AnonymousClass6(viewHolderAnimator5, iOnAnimationEnd2, i6, arrayList4, 5));
                                viewHolderAnimator5.mAnimatorSet.start();
                                break;
                            } else {
                                View view4 = flashViewHolder2.itemView;
                                FlashViewsWindowManager flashViewsWindowManager4 = flashViewsWindowManager;
                                float f7 = x2;
                                ValueAnimator valueAnimatorOfArgb2 = ValueAnimator.ofArgb(viewHolderAnimator4.mContext.getColor(viewHolderAnimator4.getColorForLayer(i5)), viewHolderAnimator4.mContext.getColor(R.color.first_card_black_layer));
                                float f8 = height3;
                                int i7 = showingViewSize2;
                                ViewHolderAnimator viewHolderAnimator6 = viewHolderAnimator4;
                                String str9 = str8;
                                valueAnimatorOfArgb2.setDuration(400L).setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
                                ViewHolderAnimator.AnonymousClass5 anonymousClass52 = new ViewHolderAnimator.AnonymousClass5(4);
                                anonymousClass52.val$view = view4;
                                VarHandle.storeStoreFence();
                                valueAnimatorOfArgb2.addUpdateListener(anonymousClass52);
                                valueAnimatorOfArgb2.start();
                                float f9 = i5;
                                view4.setTranslationZ((5.0f - f9) / 1000.0f);
                                float pivotX2 = view4.getPivotX();
                                arrayList4.add(new ViewHolderAnimator.ExpandCollapseAnimatorView(pivotX2, view4.getPivotY(), view4));
                                view4.setPivotX(pivotX2 + (view4.getWidth() / 2));
                                view4.setPivotY(0.0f);
                                float height4 = view4.getHeight();
                                float width4 = view4.getWidth();
                                ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view4, "alpha", 1.0f - (f9 * 0.05f), 1.0f);
                                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat7);
                                objectAnimatorOfFloat7.setDuration(400L);
                                arrayList3.add(objectAnimatorOfFloat7);
                                ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view4, MultiAnimViewDelegate.PROPERTY_SCALE_X, ViewHolderAnimator.getScaleRate(width3, width4, i5), 1.0f);
                                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat8);
                                objectAnimatorOfFloat8.setDuration(400L);
                                arrayList3.add(objectAnimatorOfFloat8);
                                ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(view4, MultiAnimViewDelegate.PROPERTY_SCALE_Y, ViewHolderAnimator.getScaleRate(f8, height4, i5), 1.0f);
                                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat9);
                                objectAnimatorOfFloat9.setDuration(400L);
                                arrayList3.add(objectAnimatorOfFloat9);
                                ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(view4, str5, ((f8 * f9) * 0.05f) / 2.0f, 0.0f);
                                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat10);
                                objectAnimatorOfFloat10.setDuration(400L);
                                arrayList3.add(objectAnimatorOfFloat10);
                                ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(view4, str9, -viewHolderAnimator6.getTranslationPathForExpand(i5, 2), 0.0f);
                                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat11);
                                objectAnimatorOfFloat11.setDuration(400L);
                                arrayList3.add(objectAnimatorOfFloat11);
                                View panelArrowLayout2 = flashViewsWindowManager4.getPanelArrowLayout();
                                if (i5 != i7 - 1 || panelArrowLayout2 == null) {
                                    f = width3;
                                } else {
                                    ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(panelArrowLayout2, str9, ((f7 - view4.getX()) + width3) - width4, 0.0f);
                                    COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat12);
                                    f = width3;
                                    objectAnimatorOfFloat12.setDuration(400L);
                                    arrayList3.add(objectAnimatorOfFloat12);
                                }
                                i5++;
                                str8 = str9;
                                viewHolderAnimator4 = viewHolderAnimator6;
                                x2 = f7;
                                width3 = f;
                                showingViewSize2 = i7;
                                flashBackViewAdapter3 = flashBackViewAdapter4;
                                height3 = f8;
                                flashViewsWindowManager = flashViewsWindowManager4;
                            }
                        }
                        ViewHolderAnimator viewHolderAnimator52 = viewHolderAnimator4;
                        int i62 = showingViewSize2;
                        AnimatorSet animatorSet32 = new AnimatorSet();
                        viewHolderAnimator52.mAnimatorSet = animatorSet32;
                        animatorSet32.playTogether(arrayList3);
                        viewHolderAnimator52.mAnimatorSet.removeAllListeners();
                        viewHolderAnimator52.mAnimatorSet.addListener(new ViewHolderAnimator.AnonymousClass6(viewHolderAnimator52, iOnAnimationEnd2, i62, arrayList4, 5));
                        viewHolderAnimator52.mAnimatorSet.start();
                    }
                } else {
                    viewHolderAnimator.expandPanelViewAnimatorForPortrait(iOnAnimationEnd2);
                    break;
                }
                break;
            default:
                ViewHolderAnimator viewHolderAnimator7 = this.f$0;
                IOnAnimationEnd iOnAnimationEnd3 = this.f$1;
                FlashViewsWindowManager flashViewsWindowManager5 = viewHolderAnimator7.mManager;
                if (DisplayConfigurationManager.isPortrait()) {
                    viewHolderAnimator7.collapsePanelViewAnimatorForPortrait(iOnAnimationEnd3);
                    break;
                } else {
                    boolean zIsFoldDevice2 = SettingsUtils.isFoldDevice();
                    boolean zIsTabletDevice2 = SettingsUtils.isTabletDevice();
                    boolean zIsFoldExpandMode2 = SettingsUtils.isFoldExpandMode(viewHolderAnimator7.mContext);
                    if ((zIsFoldDevice2 || zIsTabletDevice2) && (!zIsFoldDevice2 || zIsFoldExpandMode2)) {
                        viewHolderAnimator7.collapsePanelViewAnimatorForPortrait(iOnAnimationEnd3);
                        break;
                    } else {
                        boolean zIsLeftArrow = viewHolderAnimator7.isLeftArrow();
                        FlashBackViewAdapter flashBackViewAdapter5 = viewHolderAnimator7.mAdapter;
                        if (zIsLeftArrow) {
                            View view5 = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter5.holderList.get(0)).itemView;
                            float x3 = view5.getX();
                            float height5 = view5.getHeight();
                            float width5 = view5.getWidth();
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            int showingViewSize3 = flashBackViewAdapter5.getShowingViewSize();
                            ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter5.holderList.get(0)).itemView.setTranslationZ(0.005f);
                            arrayList5.add(viewHolderAnimator7.getArrowAnimator(flashViewsWindowManager5.getPanelState()));
                            int i8 = 1;
                            while (true) {
                                if (i8 < showingViewSize3) {
                                    iOnAnimationEnd = iOnAnimationEnd3;
                                    FlashBackViewAdapter.FlashViewHolder flashViewHolder3 = (FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter5.holderList.get(Integer.valueOf(i8));
                                    if (flashViewHolder3 != null) {
                                        View view6 = flashViewHolder3.itemView;
                                        int i9 = showingViewSize3;
                                        FlashViewsWindowManager flashViewsWindowManager6 = flashViewsWindowManager5;
                                        ValueAnimator valueAnimatorOfArgb3 = ValueAnimator.ofArgb(viewHolderAnimator7.mContext.getColor(R.color.first_card_black_layer), viewHolderAnimator7.mContext.getColor(viewHolderAnimator7.getColorForLayer(i8)));
                                        ViewHolderAnimator viewHolderAnimator8 = viewHolderAnimator7;
                                        String str10 = str;
                                        FlashBackViewAdapter flashBackViewAdapter6 = flashBackViewAdapter5;
                                        String str11 = str3;
                                        valueAnimatorOfArgb3.setDuration(400L).setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
                                        ViewHolderAnimator.AnonymousClass5 anonymousClass53 = new ViewHolderAnimator.AnonymousClass5(3);
                                        anonymousClass53.val$view = view6;
                                        VarHandle.storeStoreFence();
                                        valueAnimatorOfArgb3.addUpdateListener(anonymousClass53);
                                        valueAnimatorOfArgb3.start();
                                        float f10 = i8;
                                        view6.setTranslationZ((5.0f - f10) / 1000.0f);
                                        arrayList6.add(new ViewHolderAnimator.ExpandCollapseAnimatorView(view6.getPivotX(), view6.getPivotY(), view6));
                                        view6.setPivotX(0.0f);
                                        view6.setPivotY(0.0f);
                                        float height6 = view6.getHeight();
                                        float width6 = view6.getWidth();
                                        ObjectAnimator objectAnimatorOfFloat13 = ObjectAnimator.ofFloat(view6, "alpha", 1.0f, 1.0f - (f10 * 0.05f));
                                        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat13);
                                        objectAnimatorOfFloat13.setDuration(400L);
                                        arrayList5.add(objectAnimatorOfFloat13);
                                        ObjectAnimator objectAnimatorOfFloat14 = ObjectAnimator.ofFloat(view6, MultiAnimViewDelegate.PROPERTY_SCALE_X, 1.0f, ViewHolderAnimator.getScaleRate(width5, width6, i8));
                                        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat14);
                                        objectAnimatorOfFloat14.setDuration(400L);
                                        arrayList5.add(objectAnimatorOfFloat14);
                                        ObjectAnimator objectAnimatorOfFloat15 = ObjectAnimator.ofFloat(view6, str2, 1.0f, ViewHolderAnimator.getScaleRate(height5, height6, i8));
                                        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat15);
                                        objectAnimatorOfFloat15.setDuration(400L);
                                        arrayList5.add(objectAnimatorOfFloat15);
                                        ObjectAnimator objectAnimatorOfFloat16 = ObjectAnimator.ofFloat(view6, str11, 0.0f, ((height5 * f10) * 0.05f) / 2.0f);
                                        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat16);
                                        String str12 = str2;
                                        objectAnimatorOfFloat16.setDuration(400L);
                                        arrayList5.add(objectAnimatorOfFloat16);
                                        ObjectAnimator objectAnimatorOfFloat17 = ObjectAnimator.ofFloat(view6, str10, 0.0f, x3 - view6.getX());
                                        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat17);
                                        objectAnimatorOfFloat17.setDuration(400L);
                                        arrayList5.add(objectAnimatorOfFloat17);
                                        View panelArrowLayout3 = flashViewsWindowManager6.getPanelArrowLayout();
                                        if (i8 == i9 - 1 && panelArrowLayout3 != null) {
                                            ObjectAnimator objectAnimatorOfFloat18 = ObjectAnimator.ofFloat(panelArrowLayout3, str10, 0.0f, x3 - view6.getX());
                                            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat18);
                                            objectAnimatorOfFloat18.setDuration(400L);
                                            arrayList5.add(objectAnimatorOfFloat18);
                                        }
                                        i8++;
                                        showingViewSize3 = i9;
                                        str3 = str11;
                                        str = str10;
                                        iOnAnimationEnd3 = iOnAnimationEnd;
                                        flashViewsWindowManager5 = flashViewsWindowManager6;
                                        viewHolderAnimator7 = viewHolderAnimator8;
                                        flashBackViewAdapter5 = flashBackViewAdapter6;
                                        str2 = str12;
                                    }
                                } else {
                                    iOnAnimationEnd = iOnAnimationEnd3;
                                }
                            }
                            ViewHolderAnimator viewHolderAnimator9 = viewHolderAnimator7;
                            int i10 = showingViewSize3;
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            viewHolderAnimator9.mAnimatorSet = animatorSet4;
                            animatorSet4.playTogether(arrayList5);
                            viewHolderAnimator9.mAnimatorSet.removeAllListeners();
                            viewHolderAnimator9.mAnimatorSet.addListener(new ViewHolderAnimator.AnonymousClass6(viewHolderAnimator9, iOnAnimationEnd, i10, arrayList6, 4));
                            viewHolderAnimator9.mAnimatorSet.start();
                            break;
                        } else {
                            String str13 = MultiAnimViewDelegate.PROPERTY_SCALE_Y;
                            ViewHolderAnimator viewHolderAnimator10 = viewHolderAnimator7;
                            String str14 = MultiAnimViewDelegate.PROPERTY_TRANSLATION_X;
                            FlashBackViewAdapter flashBackViewAdapter7 = flashBackViewAdapter5;
                            String str15 = MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y;
                            View view7 = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter7.holderList.get(0)).itemView;
                            float x4 = view7.getX();
                            float height7 = view7.getHeight();
                            float width7 = view7.getWidth();
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            int showingViewSize4 = flashBackViewAdapter7.getShowingViewSize();
                            ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter7.holderList.get(0)).itemView.setTranslationZ(0.005f);
                            arrayList7.add(viewHolderAnimator10.getArrowAnimator(flashViewsWindowManager5.getPanelState()));
                            int i11 = 1;
                            while (i11 < showingViewSize4) {
                                FlashBackViewAdapter.FlashViewHolder flashViewHolder4 = (FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter7.holderList.get(Integer.valueOf(i11));
                                if (flashViewHolder4 == null) {
                                    IOnAnimationEnd iOnAnimationEnd4 = iOnAnimationEnd3;
                                    int i12 = showingViewSize4;
                                    ViewHolderAnimator viewHolderAnimator11 = viewHolderAnimator10;
                                    AnimatorSet animatorSet5 = new AnimatorSet();
                                    viewHolderAnimator11.mAnimatorSet = animatorSet5;
                                    animatorSet5.playTogether(arrayList7);
                                    viewHolderAnimator11.mAnimatorSet.removeAllListeners();
                                    viewHolderAnimator11.mAnimatorSet.addListener(new ViewHolderAnimator.AnonymousClass6(viewHolderAnimator11, iOnAnimationEnd4, i12, arrayList8, 3));
                                    viewHolderAnimator11.mAnimatorSet.start();
                                    break;
                                } else {
                                    View view8 = flashViewHolder4.itemView;
                                    IOnAnimationEnd iOnAnimationEnd5 = iOnAnimationEnd3;
                                    FlashBackViewAdapter flashBackViewAdapter8 = flashBackViewAdapter7;
                                    ValueAnimator valueAnimatorOfArgb4 = ValueAnimator.ofArgb(viewHolderAnimator10.mContext.getColor(R.color.first_card_black_layer), viewHolderAnimator10.mContext.getColor(viewHolderAnimator10.getColorForLayer(i11)));
                                    ViewHolderAnimator viewHolderAnimator12 = viewHolderAnimator10;
                                    String str16 = str14;
                                    float f11 = x4;
                                    int i13 = showingViewSize4;
                                    valueAnimatorOfArgb4.setDuration(400L).setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
                                    ViewHolderAnimator.AnonymousClass5 anonymousClass54 = new ViewHolderAnimator.AnonymousClass5(2);
                                    anonymousClass54.val$view = view8;
                                    VarHandle.storeStoreFence();
                                    valueAnimatorOfArgb4.addUpdateListener(anonymousClass54);
                                    valueAnimatorOfArgb4.start();
                                    float f12 = i11;
                                    view8.setTranslationZ((5.0f - f12) / 1000.0f);
                                    arrayList8.add(new ViewHolderAnimator.ExpandCollapseAnimatorView(view8.getPivotX(), view8.getPivotY(), view8));
                                    view8.setPivotX(0.0f);
                                    view8.setPivotY(0.0f);
                                    float height8 = view8.getHeight();
                                    float width8 = view8.getWidth();
                                    ObjectAnimator objectAnimatorOfFloat19 = ObjectAnimator.ofFloat(view8, "alpha", 1.0f, 1.0f - (f12 * 0.05f));
                                    COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat19);
                                    String str17 = str15;
                                    objectAnimatorOfFloat19.setDuration(400L);
                                    arrayList7.add(objectAnimatorOfFloat19);
                                    ObjectAnimator objectAnimatorOfFloat20 = ObjectAnimator.ofFloat(view8, MultiAnimViewDelegate.PROPERTY_SCALE_X, 1.0f, ViewHolderAnimator.getScaleRate(width7, width8, i11));
                                    COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat20);
                                    objectAnimatorOfFloat20.setDuration(400L);
                                    arrayList7.add(objectAnimatorOfFloat20);
                                    String str18 = str13;
                                    ObjectAnimator objectAnimatorOfFloat21 = ObjectAnimator.ofFloat(view8, str18, 1.0f, ViewHolderAnimator.getScaleRate(height7, height8, i11));
                                    COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat21);
                                    objectAnimatorOfFloat21.setDuration(400L);
                                    arrayList7.add(objectAnimatorOfFloat21);
                                    ObjectAnimator objectAnimatorOfFloat22 = ObjectAnimator.ofFloat(view8, str17, 0.0f, ((height7 * f12) * 0.05f) / 2.0f);
                                    COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat22);
                                    int i14 = i11;
                                    objectAnimatorOfFloat22.setDuration(400L);
                                    arrayList7.add(objectAnimatorOfFloat22);
                                    ObjectAnimator objectAnimatorOfFloat23 = ObjectAnimator.ofFloat(view8, str16, 0.0f, (((width7 * f12) * 0.05f) / 2.0f) + (f11 - view8.getX()));
                                    COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat23);
                                    float f13 = width7;
                                    objectAnimatorOfFloat23.setDuration(400L);
                                    arrayList7.add(objectAnimatorOfFloat23);
                                    View panelArrowLayout4 = flashViewsWindowManager5.getPanelArrowLayout();
                                    if (i14 == i13 - 1 && panelArrowLayout4 != null) {
                                        ObjectAnimator objectAnimatorOfFloat24 = ObjectAnimator.ofFloat(panelArrowLayout4, str16, 0.0f, ((f11 - view8.getX()) + f13) - width8);
                                        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat24);
                                        objectAnimatorOfFloat24.setDuration(400L);
                                        arrayList7.add(objectAnimatorOfFloat24);
                                    }
                                    int i15 = i14 + 1;
                                    x4 = f11;
                                    str13 = str18;
                                    str15 = str17;
                                    str14 = str16;
                                    showingViewSize4 = i13;
                                    width7 = f13;
                                    viewHolderAnimator10 = viewHolderAnimator12;
                                    flashBackViewAdapter7 = flashBackViewAdapter8;
                                    i11 = i15;
                                    iOnAnimationEnd3 = iOnAnimationEnd5;
                                }
                            }
                            IOnAnimationEnd iOnAnimationEnd42 = iOnAnimationEnd3;
                            int i122 = showingViewSize4;
                            ViewHolderAnimator viewHolderAnimator112 = viewHolderAnimator10;
                            AnimatorSet animatorSet52 = new AnimatorSet();
                            viewHolderAnimator112.mAnimatorSet = animatorSet52;
                            animatorSet52.playTogether(arrayList7);
                            viewHolderAnimator112.mAnimatorSet.removeAllListeners();
                            viewHolderAnimator112.mAnimatorSet.addListener(new ViewHolderAnimator.AnonymousClass6(viewHolderAnimator112, iOnAnimationEnd42, i122, arrayList8, 3));
                            viewHolderAnimator112.mAnimatorSet.start();
                        }
                    }
                }
                break;
        }
    }
}
