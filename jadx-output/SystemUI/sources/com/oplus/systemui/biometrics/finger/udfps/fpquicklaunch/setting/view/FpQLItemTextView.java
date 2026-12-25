package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.android.systemui.R;
import com.android.wm.shell.back.CrossBackAnimationExt;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.BitmapUtils;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplus.util.OplusDarkModeUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLItemTextView extends AppCompatTextView {
    public static final String TAG = "FpQLItemTextView";
    private Bitmap mAppBitmap;
    public float mAppBitmapSize;
    private Bitmap mAppCloneBitmap;
    private Rect mBounds;
    private Integer mCachedUserId;
    public float mCloneBitmapSize;
    private Bitmap mDrawBitmap;
    public float mEmptyAppBitmapSize;
    private final Lazy mEmptyBitmap$delegate;
    public float mEmptyRemoveSix;
    private final Lazy mForegroundSize$delegate;
    public float mHeight;
    private ItemInfo mItemInfo;
    private Paint mPaint;
    private final Lazy mRemoveBitmap$delegate;
    public float mRemoveBitmapSize;
    public float mRemoveSix;
    private final Resources mResources;
    private Bitmap mShortCutBitmap;
    public float mShortcutBitmapSize;
    private final Lazy mStyleIconSize$delegate;
    private final Lazy mTextDrawablePadding$delegate;
    public float mWidth;
    private final Lazy shortcutIconMargin$delegate;
    private final Lazy uxIconMargin$delegate;
    public static final Companion Companion = new Companion();
    public static final int NORMAL_TEXT_COLOR = Color.parseColor(CrossBackAnimationExt.BACKGROUND_COLOR_NIGHT);
    public static final int NORMAL_TEXT_COLOR_DARK = Color.parseColor("#FFFFFFFF");
    public static final int DISABLE_TEXT_COLOR = Color.parseColor("#26000000");
    public static final int DISABLE_TEXT_COLOR_DARK = Color.parseColor("#26FFFFFF");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view.FpQLItemTextView$applyFpQLItem$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ItemInfo $itemInfo;
        Object L$0;
        int label;
        final /* synthetic */ FpQLItemTextView this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view.FpQLItemTextView$applyFpQLItem$1$1, reason: invalid class name and collision with other inner class name */
        final class C06811 extends SuspendLambda implements Function2 {
            final /* synthetic */ ItemInfo $itemInfo;
            int label;
            final /* synthetic */ FpQLItemTextView this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06811(ItemInfo itemInfo, FpQLItemTextView fpQLItemTextView, Continuation continuation) {
                super(2, continuation);
                this.this$0 = fpQLItemTextView;
                this.$itemInfo = itemInfo;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C06811(this.$itemInfo, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C06811) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return FpQLItemTextView.access$createItemViewIcon(this.this$0, this.$itemInfo);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ItemInfo itemInfo, FpQLItemTextView fpQLItemTextView, Continuation continuation) {
            super(2, continuation);
            this.$itemInfo = itemInfo;
            this.this$0 = fpQLItemTextView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$itemInfo, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L1a
                if (r1 != r2) goto L14
                java.lang.Object r0 = r7.L$0
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo r0 = (com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo) r0
                kotlin.ResultKt.throwOnFailure(r8)
                goto L41
            L14:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                return r3
            L1a:
                kotlin.ResultKt.throwOnFailure(r8)
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo r8 = r7.$itemInfo
                android.graphics.drawable.Drawable r8 = r8.getIconDrawable()
                if (r8 != 0) goto L46
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo r8 = r7.$itemInfo
                kotlinx.coroutines.CoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getIO()
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view.FpQLItemTextView$applyFpQLItem$1$1 r4 = new com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view.FpQLItemTextView$applyFpQLItem$1$1
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view.FpQLItemTextView r5 = r7.this$0
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo r6 = r7.$itemInfo
                r4.<init>(r6, r5, r3)
                r7.L$0 = r8
                r7.label = r2
                java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r4, r7)
                if (r1 != r0) goto L3f
                return r0
            L3f:
                r0 = r8
                r8 = r1
            L41:
                android.graphics.drawable.Drawable r8 = (android.graphics.drawable.Drawable) r8
                r0.setIconDrawable(r8)
            L46:
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo r8 = r7.$itemInfo
                android.graphics.drawable.Drawable r8 = r8.getIconDrawable()
                if (r8 == 0) goto L5e
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view.FpQLItemTextView r0 = r7.this$0
                boolean r0 = r0.isEnabled()
                if (r0 != 0) goto L59
                r0 = 38
                goto L5b
            L59:
                r0 = 255(0xff, float:3.57E-43)
            L5b:
                r8.setAlpha(r0)
            L5e:
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view.FpQLItemTextView r8 = r7.this$0
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo r0 = r7.$itemInfo
                android.graphics.drawable.Drawable r0 = r0.getIconDrawable()
                r8.setCompoundDrawables(r3, r0, r3, r3)
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view.FpQLItemTextView r8 = r7.this$0
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo r8 = r8.getMItemInfo()
                if (r8 == 0) goto L7a
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo r7 = r7.$itemInfo
                android.graphics.drawable.Drawable r7 = r7.getIconDrawable()
                r8.setIconDrawable(r7)
            L7a:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view.FpQLItemTextView.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static float $r8$lambda$FjdXCdSX4nmtppOe9WMNfisP5pU(FpQLItemTextView fpQLItemTextView) {
        float f = fpQLItemTextView.mAppBitmapSize;
        return (f - ((fpQLItemTextView.getMStyleIconSize() / fpQLItemTextView.mHeight) * f)) / 2.0f;
    }

    /* renamed from: $r8$lambda$eDiU-SPRs6qVsRMfC0JR30wSDfo, reason: not valid java name */
    public static float m10169$r8$lambda$eDiUSPRs6qVsRMfC0JR30wSDfo(FpQLItemTextView fpQLItemTextView) {
        float f = fpQLItemTextView.mShortcutBitmapSize;
        return (f - ((fpQLItemTextView.getMStyleIconSize() / fpQLItemTextView.mHeight) * f)) / 2.0f;
    }

    public static float $r8$lambda$g2m3jKUBpYjhlEhOkGHHvW6wZq0(FpQLItemTextView fpQLItemTextView) throws Resources.NotFoundException {
        return ((((fpQLItemTextView.getMStyleIconSize() / fpQLItemTextView.mHeight) * fpQLItemTextView.mAppBitmapSize) - fpQLItemTextView.mResources.getDimension(R.dimen.Keyguard_fp_ql_Item_normal_app_bitmap_size)) / 2.0f) + fpQLItemTextView.mResources.getDimension(R.dimen.Keyguard_fp_ql_Item_text_drawable_padding);
    }

    public FpQLItemTextView(Context context, AttributeSet attributeSet, int i) {
        Display defaultDisplay;
        super(context, attributeSet, i);
        this.mResources = context.getResources();
        int i2 = 0;
        FpQLItemTextView$$ExternalSyntheticLambda0 fpQLItemTextView$$ExternalSyntheticLambda0 = new FpQLItemTextView$$ExternalSyntheticLambda0(i2);
        fpQLItemTextView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mStyleIconSize$delegate = LazyKt__LazyJVMKt.lazy(fpQLItemTextView$$ExternalSyntheticLambda0);
        int i3 = 1;
        FpQLItemTextView$$ExternalSyntheticLambda0 fpQLItemTextView$$ExternalSyntheticLambda02 = new FpQLItemTextView$$ExternalSyntheticLambda0(i3);
        fpQLItemTextView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mForegroundSize$delegate = LazyKt__LazyJVMKt.lazy(fpQLItemTextView$$ExternalSyntheticLambda02);
        FpQLItemTextView$$ExternalSyntheticLambda0 fpQLItemTextView$$ExternalSyntheticLambda03 = new FpQLItemTextView$$ExternalSyntheticLambda0(2);
        fpQLItemTextView$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.uxIconMargin$delegate = LazyKt__LazyJVMKt.lazy(fpQLItemTextView$$ExternalSyntheticLambda03);
        FpQLItemTextView$$ExternalSyntheticLambda0 fpQLItemTextView$$ExternalSyntheticLambda04 = new FpQLItemTextView$$ExternalSyntheticLambda0(3);
        fpQLItemTextView$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.shortcutIconMargin$delegate = LazyKt__LazyJVMKt.lazy(fpQLItemTextView$$ExternalSyntheticLambda04);
        FpQLItemTextView$$ExternalSyntheticLambda0 fpQLItemTextView$$ExternalSyntheticLambda05 = new FpQLItemTextView$$ExternalSyntheticLambda0(4);
        fpQLItemTextView$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        this.mTextDrawablePadding$delegate = LazyKt__LazyJVMKt.lazy(fpQLItemTextView$$ExternalSyntheticLambda05);
        FpQLItemTextView$$ExternalSyntheticLambda5 fpQLItemTextView$$ExternalSyntheticLambda5 = new FpQLItemTextView$$ExternalSyntheticLambda5(i2);
        fpQLItemTextView$$ExternalSyntheticLambda5.f$0 = context;
        fpQLItemTextView$$ExternalSyntheticLambda5.f$1 = this;
        VarHandle.storeStoreFence();
        this.mEmptyBitmap$delegate = LazyKt__LazyJVMKt.lazy(fpQLItemTextView$$ExternalSyntheticLambda5);
        FpQLItemTextView$$ExternalSyntheticLambda5 fpQLItemTextView$$ExternalSyntheticLambda52 = new FpQLItemTextView$$ExternalSyntheticLambda5(i3);
        fpQLItemTextView$$ExternalSyntheticLambda52.f$0 = context;
        fpQLItemTextView$$ExternalSyntheticLambda52.f$1 = this;
        VarHandle.storeStoreFence();
        this.mRemoveBitmap$delegate = LazyKt__LazyJVMKt.lazy(fpQLItemTextView$$ExternalSyntheticLambda52);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        float f = displayMetrics.density;
        this.mEmptyAppBitmapSize = getDimension(f, R.dimen.Keyguard_fp_ql_Item_normal_app_bitmap_size);
        this.mHeight = getDimension(f, R.dimen.Keyguard_fp_ql_Item_view_height);
        this.mWidth = getDimension(f, R.dimen.Keyguard_fp_ql_Item_view_width);
        this.mCloneBitmapSize = getDimension(f, R.dimen.Keyguard_fp_ql_Item_clone_size);
        this.mRemoveBitmapSize = getDimension(f, R.dimen.Keyguard_fp_ql_Item_remove_size);
        this.mShortcutBitmapSize = getDimension(f, R.dimen.Keyguard_fp_ql_Item_shortcut_bitmap_size);
        this.mRemoveSix = getDimension(f, R.dimen.Keyguard_fp_ql_Item_left_top_margin);
        this.mEmptyRemoveSix = (this.mHeight - this.mEmptyAppBitmapSize) / 2.0f;
        this.mAppBitmapSize = getDimension(f, R.dimen.Keyguard_fp_ql_Item_app_bitmap_size);
        this.mPaint = new Paint(3);
    }

    public static final Drawable access$createItemViewIcon(FpQLItemTextView fpQLItemTextView, ItemInfo itemInfo) {
        BitmapDrawable bitmapDrawable;
        synchronized (fpQLItemTextView) {
            try {
                Drawable appIcon = itemInfo.getAppIcon();
                Bitmap bitmapDrawable2Bitmap = appIcon != null ? BitmapUtils.drawable2Bitmap(appIcon) : null;
                fpQLItemTextView.mAppBitmap = bitmapDrawable2Bitmap;
                boolean z = true;
                if (bitmapDrawable2Bitmap != null) {
                    int i = (int) fpQLItemTextView.mAppBitmapSize;
                    fpQLItemTextView.mAppBitmap = Bitmap.createScaledBitmap(bitmapDrawable2Bitmap, i, i, true);
                }
                Drawable shortcutIcon = itemInfo.getShortcutIcon();
                fpQLItemTextView.mShortCutBitmap = shortcutIcon != null ? BitmapUtils.drawable2Bitmap(shortcutIcon) : null;
                if (itemInfo.getViewAction() != 2) {
                    z = false;
                }
                fpQLItemTextView.mDrawBitmap = fpQLItemTextView.createItemViewBitmap(z);
                bitmapDrawable = new BitmapDrawable(fpQLItemTextView.mResources, fpQLItemTextView.mDrawBitmap);
                Rect rect = new Rect(0, 0, bitmapDrawable.getIntrinsicWidth(), bitmapDrawable.getIntrinsicHeight());
                fpQLItemTextView.mBounds = rect;
                bitmapDrawable.setBounds(rect);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bitmapDrawable;
    }

    private final Bitmap getAppCloneBitmap() {
        Bitmap bitmapDrawable2Bitmap;
        ItemInfo itemInfo = this.mItemInfo;
        Bitmap bitmapCreateScaledBitmap = null;
        Integer numValueOf = itemInfo != null ? Integer.valueOf(itemInfo.getUserId()) : null;
        if (!Intrinsics.areEqual(this.mCachedUserId, numValueOf)) {
            Bitmap bitmap = this.mAppCloneBitmap;
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.mAppCloneBitmap = null;
            this.mCachedUserId = numValueOf;
        }
        Bitmap bitmap2 = this.mAppCloneBitmap;
        if (bitmap2 != null) {
            return bitmap2;
        }
        if (numValueOf != null) {
            UserHandle userHandleOf = UserHandle.of(numValueOf.intValue());
            int iMax = (int) (Math.max((((this.mWidth - this.mRemoveSix) - this.mCloneBitmapSize) - getUxIconMargin()) + getShortcutIconMargin(), (((this.mHeight - this.mRemoveSix) - this.mCloneBitmapSize) - getUxIconMargin()) + getShortcutIconMargin()) * getResources().getDisplayMetrics().density);
            FpQLHelper companion = FpQLHelper.Companion.getInstance(getContext());
            int i = (int) this.mCloneBitmapSize;
            Drawable userBadgeForDensity = companion.getMPm().getUserBadgeForDensity(userHandleOf, iMax);
            if (userBadgeForDensity == null) {
                userBadgeForDensity = companion.getUxIconDrawable(getContext().getPackageName(), R.drawable.fp_ql_setting_app_clone, false);
            }
            if (userBadgeForDensity != null && (bitmapDrawable2Bitmap = BitmapUtils.drawable2Bitmap(userBadgeForDensity)) != null) {
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDrawable2Bitmap, i, i, true);
            }
            this.mAppCloneBitmap = bitmapCreateScaledBitmap;
        }
        return bitmapCreateScaledBitmap;
    }

    private final int getDisableTextColor() {
        return OplusDarkModeUtil.isNightMode(((TextView) this).mContext) ? DISABLE_TEXT_COLOR_DARK : DISABLE_TEXT_COLOR;
    }

    private final Bitmap getMEmptyBitmap() {
        return (Bitmap) this.mEmptyBitmap$delegate.getValue();
    }

    private final float getMForegroundSize() {
        return ((Number) this.mForegroundSize$delegate.getValue()).floatValue();
    }

    private final Bitmap getMRemoveBitmap() {
        return (Bitmap) this.mRemoveBitmap$delegate.getValue();
    }

    private final float getMStyleIconSize() {
        return ((Number) this.mStyleIconSize$delegate.getValue()).floatValue();
    }

    private final float getMTextDrawablePadding() {
        return ((Number) this.mTextDrawablePadding$delegate.getValue()).floatValue();
    }

    private final int getNormalTextColor() {
        return OplusDarkModeUtil.isNightMode(((TextView) this).mContext) ? NORMAL_TEXT_COLOR_DARK : NORMAL_TEXT_COLOR;
    }

    private final float getShortcutIconMargin() {
        return ((Number) this.shortcutIconMargin$delegate.getValue()).floatValue();
    }

    private final float getUxIconMargin() {
        return ((Number) this.uxIconMargin$delegate.getValue()).floatValue();
    }

    public final void applyFpQLItem(ItemInfo itemInfo) {
        this.mItemInfo = itemInfo;
        setEnabled(itemInfo.getViewAction() != 1);
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(itemInfo, this, null), 3);
        setContentDescription(TextUtils.isEmpty(itemInfo.getTitle()) ? FpQLHelper.Companion.getInstance(getContext()).getLabelByItemInfo(itemInfo) : itemInfo.getTitle());
        if (itemInfo.getViewAction() != 2 && itemInfo.getViewType() != 0) {
            setTextColor(!isEnabled() ? getDisableTextColor() : getNormalTextColor());
            setText(itemInfo.getTitle());
            setCompoundDrawablePadding((int) getMTextDrawablePadding());
        }
        invalidate();
    }

    public final Bitmap createItemViewBitmap(boolean z) {
        ItemInfo itemInfo;
        ItemInfo itemInfo2;
        ItemInfo itemInfo3;
        Bitmap mRemoveBitmap;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) this.mWidth, (int) this.mHeight, Bitmap.Config.ARGB_8888);
        try {
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            ItemInfo itemInfo4 = this.mItemInfo;
            if (itemInfo4 == null || itemInfo4.getViewType() != 0) {
                ItemInfo itemInfo5 = this.mItemInfo;
                Boolean boolIsClone = itemInfo5 != null ? itemInfo5.isClone() : null;
                boolIsClone.getClass();
                if (boolIsClone.booleanValue()) {
                    Bitmap bitmap = this.mAppBitmap;
                    if (bitmap != null) {
                        float f = this.mRemoveSix;
                        canvas.drawBitmap(bitmap, f, f, this.mPaint);
                    }
                    Bitmap appCloneBitmap = getAppCloneBitmap();
                    if (appCloneBitmap != null) {
                        canvas.drawBitmap(appCloneBitmap, (((this.mWidth - this.mRemoveSix) - this.mCloneBitmapSize) - getUxIconMargin()) + getShortcutIconMargin(), (((this.mHeight - this.mRemoveSix) - this.mCloneBitmapSize) - getUxIconMargin()) + getShortcutIconMargin(), this.mPaint);
                    }
                } else {
                    ItemInfo itemInfo6 = this.mItemInfo;
                    if (itemInfo6 == null || itemInfo6.getViewType() != 1) {
                        ItemInfo itemInfo7 = this.mItemInfo;
                        if ((itemInfo7 != null && itemInfo7.getViewType() == 3) || (((itemInfo = this.mItemInfo) != null && itemInfo.getViewType() == 4) || ((itemInfo2 = this.mItemInfo) != null && itemInfo2.getViewType() == 2))) {
                            Bitmap bitmap2 = this.mAppBitmap;
                            if (bitmap2 != null) {
                                float f2 = this.mRemoveSix;
                                canvas.drawBitmap(bitmap2, f2, f2, this.mPaint);
                            }
                            Bitmap bitmap3 = this.mShortCutBitmap;
                            if (bitmap3 != null) {
                                bitmap3.getClass();
                                float f3 = this.mShortcutBitmapSize;
                                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap3, (int) f3, (int) f3, true);
                                this.mShortCutBitmap = bitmapCreateScaledBitmap;
                                bitmapCreateScaledBitmap.getClass();
                                canvas.drawBitmap(bitmapCreateScaledBitmap, (((this.mWidth - this.mRemoveSix) - this.mShortcutBitmapSize) - getUxIconMargin()) + getShortcutIconMargin(), (((this.mHeight - this.mRemoveSix) - this.mShortcutBitmapSize) - getUxIconMargin()) + getShortcutIconMargin(), this.mPaint);
                            }
                        }
                    } else {
                        Bitmap bitmap4 = this.mAppBitmap;
                        if (bitmap4 != null) {
                            float f4 = this.mRemoveSix;
                            canvas.drawBitmap(bitmap4, f4, f4, this.mPaint);
                        }
                    }
                }
            } else {
                Bitmap mEmptyBitmap = getMEmptyBitmap();
                if (mEmptyBitmap != null) {
                    float f5 = this.mEmptyRemoveSix;
                    canvas.drawBitmap(mEmptyBitmap, f5, f5, this.mPaint);
                }
            }
            if (z && (((itemInfo3 = this.mItemInfo) == null || itemInfo3.getViewType() != 0) && (mRemoveBitmap = getMRemoveBitmap()) != null)) {
                canvas.drawBitmap(mRemoveBitmap, this.mWidth - this.mRemoveBitmapSize, 0.0f, this.mPaint);
            }
            return bitmapCreateBitmap;
        } catch (Exception e) {
            Log.e(TAG, "createItemViewBitmap error: " + e.getMessage());
            return bitmapCreateBitmap;
        }
    }

    public final float dp(Context context, int i) {
        return px(context, i) / context.getResources().getDisplayMetrics().density;
    }

    public final float getDimension(float f, int i) {
        return dp(getContext(), i) * f;
    }

    public final Bitmap getEmptyBitmap() {
        return getMEmptyBitmap();
    }

    public final Bitmap getMAppBitmap() {
        return this.mAppBitmap;
    }

    public final float getMAppBitmapSize() {
        return this.mAppBitmapSize;
    }

    public final float getMCloneBitmapSize() {
        return this.mCloneBitmapSize;
    }

    public final float getMEmptyAppBitmapSize() {
        return this.mEmptyAppBitmapSize;
    }

    public final float getMEmptyRemoveSix() {
        return this.mEmptyRemoveSix;
    }

    public final float getMHeight() {
        return this.mHeight;
    }

    public final ItemInfo getMItemInfo() {
        return this.mItemInfo;
    }

    public final Paint getMPaint() {
        return this.mPaint;
    }

    public final float getMRemoveBitmapSize() {
        return this.mRemoveBitmapSize;
    }

    public final float getMRemoveSix() {
        return this.mRemoveSix;
    }

    public final Resources getMResources() {
        return this.mResources;
    }

    public final Bitmap getMShortCutBitmap() {
        return this.mShortCutBitmap;
    }

    public final float getMShortcutBitmapSize() {
        return this.mShortcutBitmapSize;
    }

    public final float getMWidth() {
        return this.mWidth;
    }

    public final float getRemoveSix() {
        return this.mEmptyRemoveSix;
    }

    public final int px(Context context, int i) {
        return (int) context.getResources().getDimension(i);
    }

    public final void setMAppBitmap(Bitmap bitmap) {
        this.mAppBitmap = bitmap;
    }

    public final void setMAppBitmapSize(float f) {
        this.mAppBitmapSize = f;
    }

    public final void setMCloneBitmapSize(float f) {
        this.mCloneBitmapSize = f;
    }

    public final void setMEmptyAppBitmapSize(float f) {
        this.mEmptyAppBitmapSize = f;
    }

    public final void setMEmptyRemoveSix(float f) {
        this.mEmptyRemoveSix = f;
    }

    public final void setMHeight(float f) {
        this.mHeight = f;
    }

    public final void setMItemInfo(ItemInfo itemInfo) {
        this.mItemInfo = itemInfo;
    }

    public final void setMPaint(Paint paint) {
        this.mPaint = paint;
    }

    public final void setMRemoveBitmapSize(float f) {
        this.mRemoveBitmapSize = f;
    }

    public final void setMRemoveSix(float f) {
        this.mRemoveSix = f;
    }

    public final void setMShortCutBitmap(Bitmap bitmap) {
        this.mShortCutBitmap = bitmap;
    }

    public final void setMShortcutBitmapSize(float f) {
        this.mShortcutBitmapSize = f;
    }

    public final void setMWidth(float f) {
        this.mWidth = f;
    }

    public FpQLItemTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ FpQLItemTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public FpQLItemTextView(Context context) {
        this(context, null, 0, 6, null);
    }
}
