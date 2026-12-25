package com.oplus.systemui.notification.interruption.fullscreenbanner.view;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.window.reflection.WindowExtensionsConstants;
import com.android.systemui.R;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper;
import com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper$$ExternalSyntheticLambda2;
import com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper$$ExternalSyntheticLambda3;
import com.oplus.systemui.notification.utlils.DrawableWithBadge;
import com.oplus.systemui.notification.utlils.NotificationColorUtil;
import com.oplus.systemui.separate.ColumnWidthUtil;
import com.oplus.systemui.statusbar.notification.fullscreenbanner.FullScreenBannerBoostFrameRateRateHandler;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class FullScreenBanner extends LinearLayout {
    public static ReplySendListener sSendBtnListener;
    public FullScreenBannerHelper mBannerHelper;
    public final LinearLayout mBannerLayout;
    public final FullScreenBannerBoostFrameRateRateHandler mBoostFrameRateHandler;
    public final LinearLayout mBottomBtnLayout;
    public Callback mCallback;
    public final ImageView mIvAppIcon;
    public int mOrientation;
    public int mOriginTopWidth;
    public final String mPackageName;
    public RemoteEditText mReplyEditText;
    public final LinearLayout mReplyLayout;
    public Resources mResources;
    public final LinearLayout mTopBtnLayout;
    public final TextView mTvAppName;
    public final TextView mTvContent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBanner$1, reason: invalid class name */
    public final class AnonymousClass1 implements TextView.OnEditorActionListener {
        public /* synthetic */ FullScreenBanner this$0;

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) throws PendingIntent.CanceledException {
            boolean z = keyEvent == null && (i == 6 || i == 5 || i == 4);
            boolean z2 = keyEvent != null && KeyEvent.isConfirmKey(keyEvent.getKeyCode()) && keyEvent.getAction() == 0;
            if (!z && !z2) {
                return false;
            }
            if (FullScreenBanner.sSendBtnListener != null && this.this$0.mReplyEditText.length() > 0) {
                ((FullScreenBannerHelper$$ExternalSyntheticLambda3) FullScreenBanner.sSendBtnListener).onSend(this.this$0.mReplyEditText);
            }
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBanner$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws PendingIntent.CanceledException {
            switch (this.$r8$classId) {
                case 0:
                    if (FullScreenBanner.sSendBtnListener != null && ((FullScreenBanner) this.this$0).mReplyEditText.length() > 0) {
                        ((FullScreenBannerHelper$$ExternalSyntheticLambda3) FullScreenBanner.sSendBtnListener).onSend(((FullScreenBanner) this.this$0).mReplyEditText);
                        break;
                    }
                    break;
                default:
                    ((FullScreenBannerHelper$$ExternalSyntheticLambda2) this.this$0).onClick(view);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBanner$3, reason: invalid class name */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ FullScreenBanner this$0;

        @Override // java.lang.Runnable
        public final void run() {
            InputMethodManager inputMethodManager = InputMethodManager.getInstance();
            inputMethodManager.viewClicked(this.this$0.mReplyEditText);
            inputMethodManager.showSoftInput(this.this$0.mReplyEditText, 0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBanner$4, reason: invalid class name */
    public final class AnonymousClass4 implements TextWatcher {
        public /* synthetic */ FullScreenBanner this$0;
        public /* synthetic */ ImageButton val$btn;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            this.val$btn.setEnabled(this.this$0.mReplyEditText.length() != 0);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBanner$5, reason: invalid class name */
    public final class AnonymousClass5 extends ViewOutlineProvider {
        public Path mPath;
        public RectF mRect;

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            this.mPath.reset();
            this.mRect.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
            float fHeight = this.mRect.height() / 2.0f;
            this.mPath.addRoundRect(this.mRect, fHeight, fHeight, Path.Direction.CW);
            outline.setPath(this.mPath);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Builder {
        public Drawable mAvatarIcon;
        public final LinkedHashMap mBtnMap = new LinkedHashMap();
        public Callback mCallback;
        public boolean mClonedApp;
        public String mContent;
        public final Context mContext;
        public FullScreenBannerHelper mFullScreenBannerHelper;
        public Drawable mIcon;
        public boolean mIsMessageStyle;
        public String mLabel;
        public Drawable mLargeIconWithBadge;
        public FullScreenBannerHelper$$ExternalSyntheticLambda3 mSendListener;

        public Builder(Context context) {
            this.mContext = context;
        }

        public Builder setAvatarIcon(Drawable drawable) {
            this.mAvatarIcon = drawable;
            return this;
        }

        public Builder setCallback(Callback callback) {
            this.mCallback = callback;
            return this;
        }

        public Builder setCloned(boolean z) {
            this.mClonedApp = z;
            return this;
        }

        public Builder setContent(String str) {
            this.mContent = str;
            return this;
        }

        public Builder setFullScreenBannerHelper(FullScreenBannerHelper fullScreenBannerHelper) {
            this.mFullScreenBannerHelper = fullScreenBannerHelper;
            return this;
        }

        public Builder setIcon(Drawable drawable) {
            this.mIcon = drawable;
            return this;
        }

        public Builder setLabel(String str) {
            this.mLabel = str;
            return this;
        }

        public Builder setLargeIconWithBadge(Drawable drawable) {
            this.mLargeIconWithBadge = drawable;
            return this;
        }

        public Builder setMessageStyle(boolean z) {
            this.mIsMessageStyle = z;
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ReplySendListener {
    }

    public FullScreenBanner(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.mBoostFrameRateHandler = new FullScreenBannerBoostFrameRateRateHandler(this);
        String packageName = context.getPackageName();
        this.mPackageName = packageName;
        LocalBroadcastManager.getInstance(context);
        refreshResource(context);
        LayoutInflater.from(context).inflate(this.mResources.getIdentifier("notification_full_screen_banner", WindowExtensionsConstants.LAYOUT_PACKAGE, packageName), (ViewGroup) this, true);
        this.mBannerLayout = (LinearLayout) findViewById(this.mResources.getIdentifier("banner_layout", PictorialAppInfo.ID, packageName));
        this.mIvAppIcon = (ImageView) findViewById(this.mResources.getIdentifier("app_icon", PictorialAppInfo.ID, packageName));
        this.mTvAppName = (TextView) findViewById(this.mResources.getIdentifier(KeyBaseController.MAGIC_KEY_APP_NAME, PictorialAppInfo.ID, packageName));
        this.mTvContent = (TextView) findViewById(this.mResources.getIdentifier("app_content", PictorialAppInfo.ID, packageName));
        this.mTopBtnLayout = (LinearLayout) findViewById(this.mResources.getIdentifier("button_layout_top", PictorialAppInfo.ID, packageName));
        this.mBottomBtnLayout = (LinearLayout) findViewById(this.mResources.getIdentifier("button_layout_bottom", PictorialAppInfo.ID, packageName));
        this.mReplyLayout = (LinearLayout) findViewById(this.mResources.getIdentifier("reply_layout", PictorialAppInfo.ID, packageName));
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getDefaultDisplay().getMetrics(new DisplayMetrics());
    }

    private float getBannerBadgeCornerRadiusFraction() throws Resources.NotFoundException {
        int dimensionPixelSize = this.mResources.getDimensionPixelSize(R.dimen.notification_header_icon_size);
        if (dimensionPixelSize > 0) {
            return this.mResources.getDimension(R.dimen.fullscreen_banner_header_icon_radius) / dimensionPixelSize;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBannerHelper(FullScreenBannerHelper fullScreenBannerHelper) {
        this.mBannerHelper = fullScreenBannerHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setButtonPosition(LinkedHashMap<String, View.OnClickListener> linkedHashMap) {
        int[] iArr;
        int size = linkedHashMap.size();
        if (size <= 0 || size > 3) {
            return;
        }
        int i = 0;
        if (this.mOrientation != 1 || size <= 1) {
            this.mTopBtnLayout.setVisibility(0);
            this.mBottomBtnLayout.setVisibility(8);
            iArr = new int[]{this.mResources.getIdentifier("button_1", PictorialAppInfo.ID, this.mPackageName), this.mResources.getIdentifier("button_2", PictorialAppInfo.ID, this.mPackageName), this.mResources.getIdentifier("button_7", PictorialAppInfo.ID, this.mPackageName)};
        } else {
            this.mBottomBtnLayout.setVisibility(0);
            this.mTopBtnLayout.setVisibility(8);
            iArr = new int[]{this.mResources.getIdentifier("button_3", PictorialAppInfo.ID, this.mPackageName), this.mResources.getIdentifier("button_4", PictorialAppInfo.ID, this.mPackageName), this.mResources.getIdentifier("button_5", PictorialAppInfo.ID, this.mPackageName)};
        }
        for (int i2 = 0; i2 < 3; i2++) {
            Button button = (Button) findViewById(iArr[i2]);
            if (i2 < size) {
                button.setVisibility(0);
            } else {
                button.setVisibility(8);
                button.setText((CharSequence) null);
                button.setOnClickListener(null);
            }
        }
        for (Map.Entry<String, View.OnClickListener> entry : linkedHashMap.entrySet()) {
            Button button2 = (Button) findViewById(iArr[i]);
            button2.setTextColor(NotificationColorUtil.getCouiColorLabelPrimary(((LinearLayout) this).mContext));
            button2.setText(entry.getKey());
            button2.setOnClickListener(entry.getValue());
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCallback(Callback callback) {
        this.mCallback = callback;
        FullScreenBanner$$ExternalSyntheticLambda0 fullScreenBanner$$ExternalSyntheticLambda0 = new FullScreenBanner$$ExternalSyntheticLambda0();
        fullScreenBanner$$ExternalSyntheticLambda0.f$0 = callback;
        VarHandle.storeStoreFence();
        setOnClickListener(fullScreenBanner$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContent(String str) {
        this.mTvContent.setText(str);
        this.mTvContent.setTextColor(NotificationColorUtil.getCouiColorLabelSecondary(((LinearLayout) this).mContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLabel(String str) {
        this.mTvAppName.setText(str);
        this.mTvAppName.setTextColor(NotificationColorUtil.getCouiColorLabelPrimary(((LinearLayout) this).mContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSendListener(ReplySendListener replySendListener) {
        sSendBtnListener = replySendListener;
    }

    public FullScreenBannerBoostFrameRateRateHandler getBannerBoostFrameRateRateHandler() {
        return this.mBoostFrameRateHandler;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.mBannerLayout.getLayoutParams().width = this.mOriginTopWidth;
        measureChild(this.mTopBtnLayout, i, i2);
        measureChild(this.mIvAppIcon, i, i2);
        measureChild(this.mTvAppName, i, i2);
        measureChild(this.mTvContent, i, i2);
        this.mIvAppIcon.getMeasuredWidth();
        this.mTvAppName.getMeasuredWidth();
        this.mTvContent.getMeasuredWidth();
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.mBannerHelper.setBannerRealHeight(getMeasuredHeight());
        super.onSizeChanged(i, i2, i3, i4);
    }

    public final void refreshResource(Context context) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        this.mResources = resources;
        resources.getDimensionPixelSize(R.dimen.M6);
        this.mResources.getDimensionPixelSize(R.dimen.M11);
        this.mResources.getDimensionPixelSize(R.dimen.content_layout_max_width);
        this.mResources.getDimensionPixelSize(R.dimen.content_layout_min_width);
        this.mResources.getDimensionPixelSize(R.dimen.font_size_TD04);
        this.mResources.getDimensionPixelSize(R.dimen.fullscreen_banner_button_padding_horizontal);
        this.mOrientation = this.mResources.getConfiguration().orientation;
        this.mOriginTopWidth = ColumnWidthUtil.getPanelWidth(context.getApplicationContext());
    }

    public final void setIcon(Drawable drawable, boolean z, Drawable drawable2, boolean z2, Drawable drawable3) {
        if (z2 && drawable2 != null) {
            DrawableWithBadge drawableWithBadge = new DrawableWithBadge(drawable2);
            drawableWithBadge.mainPaddingFactor = 0.045f;
            drawableWithBadge.badgeSizeScale = 0.33f;
            drawableWithBadge.intrinsicContentSizePx = 0;
            drawableWithBadge.relayoutIfHasBounds();
            drawableWithBadge.setBadgeCornerRadiusFraction(getBannerBadgeCornerRadiusFraction());
            if (drawable == null || !z) {
                drawableWithBadge.setBadge(drawable);
                this.mIvAppIcon.setImageDrawable(drawableWithBadge);
                return;
            } else {
                drawableWithBadge.setBadge(drawable, ((LinearLayout) this).mContext.getDrawable(R.drawable.fp_ql_setting_app_clone));
                this.mIvAppIcon.setImageDrawable(drawableWithBadge);
                return;
            }
        }
        if (drawable3 != null) {
            this.mIvAppIcon.setImageDrawable(drawable3);
            return;
        }
        if (drawable != null && z) {
            Drawable drawable4 = ((LinearLayout) this).mContext.getDrawable(R.drawable.fp_ql_setting_app_clone);
            DrawableWithBadge drawableWithBadge2 = new DrawableWithBadge(drawable);
            drawableWithBadge2.mainPaddingFactor = 0.045f;
            drawableWithBadge2.badgeSizeScale = 0.33f;
            drawableWithBadge2.intrinsicContentSizePx = 0;
            drawableWithBadge2.relayoutIfHasBounds();
            drawableWithBadge2.setBadgeCornerRadiusFraction(getBannerBadgeCornerRadiusFraction());
            drawableWithBadge2.setBadge(drawable4);
            this.mIvAppIcon.setImageDrawable(drawableWithBadge2);
            return;
        }
        this.mIvAppIcon.setImageDrawable(drawable);
        FlavorTwoFeatureOption.INSTANCE.getClass();
        if (FlavorTwoFeatureOption.isFlavorTwoDeviceExpLessThanC()) {
            ImageView imageView = this.mIvAppIcon;
            AnonymousClass5 anonymousClass5 = new AnonymousClass5();
            anonymousClass5.mPath = new Path();
            anonymousClass5.mRect = new RectF();
            VarHandle.storeStoreFence();
            imageView.setOutlineProvider(anonymousClass5);
            imageView.setClipToOutline(true);
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        FullScreenBannerContainer fullScreenBannerContainer;
        super.setTranslationX(f);
        Callback callback = this.mCallback;
        if (callback == null || (fullScreenBannerContainer = ((FullScreenBannerHelper.AnonymousClass8) callback).this$0.mRootView) == null) {
            return;
        }
        fullScreenBannerContainer.invalidate();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        FullScreenBannerContainer fullScreenBannerContainer;
        super.setTranslationY(f);
        Callback callback = this.mCallback;
        if (callback == null || (fullScreenBannerContainer = ((FullScreenBannerHelper.AnonymousClass8) callback).this$0.mRootView) == null) {
            return;
        }
        fullScreenBannerContainer.invalidate();
    }

    public final void updateBanner(Builder builder) {
        setIcon(builder.mIcon, builder.mClonedApp, builder.mAvatarIcon, builder.mIsMessageStyle, builder.mLargeIconWithBadge);
        setLabel(builder.mLabel);
        setContent(builder.mContent);
        setButtonPosition(builder.mBtnMap);
        setCallback(builder.mCallback);
        setSendListener(builder.mSendListener);
        if (this.mReplyLayout.getVisibility() == 0) {
            this.mBottomBtnLayout.setVisibility(8);
            this.mTopBtnLayout.setVisibility(8);
        }
        Callback callback = this.mCallback;
        if (callback != null) {
            ((FullScreenBannerHelper.AnonymousClass8) callback).onBannerUpdate();
        }
    }

    public FullScreenBanner(Context context) {
        this(context, null);
    }
}
