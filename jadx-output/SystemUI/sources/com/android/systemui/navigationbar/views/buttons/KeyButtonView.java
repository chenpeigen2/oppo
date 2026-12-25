package com.android.systemui.navigationbar.views.buttons;

import android.annotation.Nullable;
import android.app.ActivityTaskManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.hardware.input.InputManagerGlobal;
import android.media.AudioManager;
import android.metrics.LogMaker;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.logging.UiEventLoggerImpl;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.R;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.assist.AssistManager$$ExternalSyntheticLambda2;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.NavigationBarDependencyEx;
import com.android.systemui.navigationbar.buttons.KeyButtonViewEx;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.res.R$styleable;
import com.android.systemui.shared.navigationbar.KeyButtonRipple;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.shared.system.QuickStepContract;
import com.oplus.wrapper.os.SystemProperties;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.stream.IntStream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class KeyButtonView extends ImageView implements ButtonInterface {
    public static final boolean DISABLE_HARDWARE_DRAW = SystemProperties.getBoolean("debug.nvg.disable_hwdraw", true);
    public static final String TAG = "KeyButtonView";
    public final AudioManager mAudioManager;
    public final AnonymousClass2 mCheckLongPress;
    public int mCode;
    public final int mContentDescriptionRes;
    public float mDarkIntensity;
    public long mDownTime;
    public boolean mGestureAborted;
    public boolean mHasOvalBg;
    public final InputManagerGlobal mInputManagerGlobal;
    public KeyButtonViewEx mKeyButtonViewEx;
    public int mKeyEventDeviceId;
    public final LauncherProxyService mLauncherProxyService;

    @VisibleForTesting
    boolean mLongClicked;
    public final MetricsLogger mMetricsLogger;
    public NavBarButtonClickLogger mNavBarButtonClickLogger;
    public View.OnClickListener mOnClickListener;
    public final Paint mOvalBgPaint;
    public final AnonymousClass2 mPlayClickSoundRunnable;
    public final boolean mPlaySounds;
    public final KeyButtonRipple mRipple;
    public int mTouchDownX;
    public int mTouchDownY;
    public final UiEventLogger mUiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.buttons.KeyButtonView$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ KeyButtonView this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    if (this.this$0.isPressed()) {
                        if (!this.this$0.isLongClickable()) {
                            KeyButtonView keyButtonView = this.this$0;
                            if (keyButtonView.mCode != 0) {
                                keyButtonView.sendEvent(0, 128);
                                this.this$0.sendAccessibilityEvent(2);
                            }
                            this.this$0.mLongClicked = true;
                            break;
                        } else {
                            FeatureOption.INSTANCE.getClass();
                            if (FeatureOption.sOplusSystemUiNavigationBarUi) {
                                ActivityManagerWrapper.getInstance().getClass();
                                if (ActivityTaskManager.getService().getLockTaskModeState() != 2) {
                                    this.this$0.sendEvent(0, 128);
                                }
                            }
                            this.this$0.performLongClick();
                            this.this$0.mLongClicked = true;
                            break;
                        }
                    }
                    break;
                default:
                    this.this$0.playSoundEffect(0);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes3.dex */
    public enum NavBarButtonEvent implements UiEventLogger.UiEventEnum {
        NAVBAR_HOME_BUTTON_TAP(533),
        NAVBAR_BACK_BUTTON_TAP(534),
        NAVBAR_OVERVIEW_BUTTON_TAP(535),
        NAVBAR_IME_SWITCHER_BUTTON_TAP(923),
        NAVBAR_HOME_BUTTON_LONGPRESS(536),
        NAVBAR_BACK_BUTTON_LONGPRESS(537),
        NAVBAR_OVERVIEW_BUTTON_LONGPRESS(538),
        NAVBAR_IME_SWITCHER_BUTTON_LONGPRESS(1799),
        NONE(0);

        private final int mId;

        NavBarButtonEvent(int i) {
            this.mId = i;
        }

        public int getId() {
            return this.mId;
        }
    }

    @VisibleForTesting
    public KeyButtonView(Context context, AttributeSet attributeSet, int i, InputManagerGlobal inputManagerGlobal, UiEventLogger uiEventLogger) {
        super(context, attributeSet);
        this.mMetricsLogger = (MetricsLogger) Dependency.sDependency.getDependencyInner(MetricsLogger.class);
        this.mOvalBgPaint = new Paint(3);
        this.mHasOvalBg = false;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPlayClickSoundRunnable = anonymousClass2;
        this.mKeyEventDeviceId = -1;
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(0);
        anonymousClass22.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCheckLongPress = anonymousClass22;
        this.mUiEventLogger = uiEventLogger;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.KeyButtonView, i, 0);
        this.mCode = typedArrayObtainStyledAttributes.getInteger(1, 0);
        this.mPlaySounds = typedArrayObtainStyledAttributes.getBoolean(2, true);
        TypedValue typedValue = new TypedValue();
        if (typedArrayObtainStyledAttributes.getValue(0, typedValue)) {
            this.mContentDescriptionRes = typedValue.resourceId;
        }
        typedArrayObtainStyledAttributes.recycle();
        setClickable(true);
        this.mAudioManager = (AudioManager) context.getSystemService("audio");
        KeyButtonRipple keyButtonRipple = new KeyButtonRipple(context, R.dimen.key_button_ripple_max_width, this);
        this.mRipple = keyButtonRipple;
        keyButtonRipple.setDisableHardwareDraw(DISABLE_HARDWARE_DRAW);
        this.mLauncherProxyService = (LauncherProxyService) Dependency.sDependency.getDependencyInner(LauncherProxyService.class);
        this.mInputManagerGlobal = inputManagerGlobal;
        setBackground(keyButtonRipple);
        setWillNotDraw(false);
        forceHasOverlappingRendering(false);
    }

    @Nullable
    private CharSequence getAccessibilityLongClickActionLabel() {
        if (getId() == R.id.ime_switcher) {
            return getContext().getText(android.R.string.mediasize_chinese_roc_8k);
        }
        return null;
    }

    private KeyButtonViewEx getKeyButtonViewEx() {
        if (this.mKeyButtonViewEx == null) {
            this.mKeyButtonViewEx = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getKeyButtonViewEx();
        }
        return this.mKeyButtonViewEx;
    }

    @Override // com.android.systemui.navigationbar.views.buttons.ButtonInterface
    public final void abortCurrentGesture() {
        int[] iArr;
        Log.d("b/63783866", "KeyButtonView.abortCurrentGesture");
        if (this.mCode != 0) {
            sendEvent(1, 32);
        }
        if (this.mCode == 3 && (iArr = ((AssistManager) Dependency.sDependency.getDependencyInner(AssistManager.class)).mAssistOverrideInvocationTypes) != null) {
            IntStream intStreamStream = Arrays.stream(iArr);
            AssistManager$$ExternalSyntheticLambda2 assistManager$$ExternalSyntheticLambda2 = new AssistManager$$ExternalSyntheticLambda2();
            assistManager$$ExternalSyntheticLambda2.f$0 = 5;
            VarHandle.storeStoreFence();
            if (intStreamStream.anyMatch(assistManager$$ExternalSyntheticLambda2)) {
                this.mRipple.mSpeedUpNextFade = true;
            }
        }
        setPressed(false);
        this.mRipple.mHandler.removeCallbacksAndMessages(null);
        this.mGestureAborted = true;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        if (this.mHasOvalBg) {
            float fMin = Math.min(getWidth(), getHeight());
            canvas2 = canvas;
            canvas2.drawOval(0.0f, 0.0f, fMin, fMin, this.mOvalBgPaint);
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
    }

    @Override // android.view.View
    public final boolean isClickable() {
        return this.mCode != 0 || super.isClickable();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = this.mContentDescriptionRes;
        if (i != 0) {
            setContentDescription(((ImageView) this).mContext.getString(i));
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, null));
            if (isLongClickable()) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, getAccessibilityLongClickActionLabel()));
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        boolean zShouldShowSwipeUpUI = this.mLauncherProxyService.shouldShowSwipeUpUI();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mGestureAborted = false;
        }
        if (this.mGestureAborted) {
            setPressed(false);
            return false;
        }
        getKeyButtonViewEx().onMotionEvent(motionEvent, this.mCode);
        if (action == 0) {
            this.mRipple.setIsFoldOpenLayout(Boolean.valueOf(((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getNarBarViewControlEx().isGetFoldOpenNavigationLayout(((ImageView) this).mContext)));
            if (LogUtil.getNormalDebug()) {
                String str = TAG;
                StringBuilder sb = new StringBuilder("onTouchEvent DownEvent:");
                sb.append(motionEvent);
                sb.append(",mCode:");
                ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mCode, LogUtil.TAG_NAVBAR, str, sb);
            }
            this.mKeyEventDeviceId = getKeyButtonViewEx().getKeyEventDeviceId(motionEvent);
            this.mDownTime = SystemClock.uptimeMillis();
            this.mLongClicked = false;
            this.mTouchDownX = (int) motionEvent.getX();
            this.mTouchDownY = (int) motionEvent.getY();
            if (this.mCode != 0) {
                sendEvent(0, 0, this.mDownTime);
            } else {
                performHapticFeedback(1);
            }
            setPressed(true);
            if (!zShouldShowSwipeUpUI && this.mPlaySounds) {
                getKeyButtonViewEx().getGestureUIHandler().post(this.mPlayClickSoundRunnable);
            }
            removeCallbacks(this.mCheckLongPress);
            postDelayed(this.mCheckLongPress, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                Context context = getContext();
                int i = QuickStepContract.$r8$clinit;
                float scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop() * 3.0f;
                if (Math.abs(x - this.mTouchDownX) > scaledTouchSlop || Math.abs(y - this.mTouchDownY) > scaledTouchSlop) {
                    setPressed(false);
                    removeCallbacks(this.mCheckLongPress);
                    return true;
                }
            } else if (action == 3) {
                if (LogUtil.getNormalDebug()) {
                    String str2 = TAG;
                    StringBuilder sb2 = new StringBuilder("onTouchEvent CancelEvent:");
                    sb2.append(motionEvent);
                    sb2.append(",mCode:");
                    ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mCode, LogUtil.TAG_NAVBAR, str2, sb2);
                }
                setPressed(false);
                if (this.mCode != 0) {
                    sendEvent(1, 32);
                }
                removeCallbacks(this.mCheckLongPress);
                return true;
            }
            return true;
        }
        if (LogUtil.getNormalDebug()) {
            String str3 = TAG;
            StringBuilder sb3 = new StringBuilder("onTouchEvent UpEvent:");
            sb3.append(motionEvent);
            sb3.append(",mCode:");
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mCode, LogUtil.TAG_NAVBAR, str3, sb3);
        }
        boolean z = isPressed() && !this.mLongClicked;
        setPressed(false);
        if (zShouldShowSwipeUpUI && z) {
            performHapticFeedback(1);
            if (this.mPlaySounds) {
                getKeyButtonViewEx().getGestureUIHandler().post(this.mPlayClickSoundRunnable);
            }
        }
        if (this.mCode != 0) {
            if (z) {
                sendEvent(1, 0);
                sendAccessibilityEvent(1);
            } else {
                sendEvent(1, 32);
            }
        } else if (z && (onClickListener = this.mOnClickListener) != null) {
            onClickListener.onClick(this);
            sendAccessibilityEvent(1);
        }
        removeCallbacks(this.mCheckLongPress);
        return true;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i != 0) {
            jumpDrawablesToCurrentState();
        }
    }

    public final boolean performAccessibilityActionInternal(int i, Bundle bundle) {
        if (i != 16 || this.mCode == 0) {
            if (i != 32 || this.mCode == 0) {
                return super.performAccessibilityActionInternal(i, bundle);
            }
            sendEvent(0, 128);
            sendEvent(1, 0);
            sendAccessibilityEvent(2);
            return true;
        }
        sendEvent(0, 0, SystemClock.uptimeMillis());
        sendEvent(1, 0);
        sendAccessibilityEvent(1);
        if (!this.mPlaySounds) {
            return true;
        }
        getKeyButtonViewEx().getGestureUIHandler().post(this.mPlayClickSoundRunnable);
        return true;
    }

    @Override // android.view.View
    public final void playSoundEffect(int i) {
        if (this.mPlaySounds) {
            this.mAudioManager.playSoundEffect(i, OsBinderCacheUtils.getCurrentUserId());
        }
    }

    public final void sendEvent(int i, int i2, long j) {
        long j2;
        NavBarButtonEvent navBarButtonEvent;
        if (getKeyButtonViewEx().sendEvent(this.mCode, ((ImageView) this).mContext)) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            String str = TAG;
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "sendEvent action:", ",code:");
            RectList$$ExternalSyntheticOutline0.m(this.mCode, i2, ",flags:", ",when:", sbM);
            j2 = j;
            sbM.append(j2);
            LogUtil.d(LogUtil.TAG_NAVBAR, str, sbM.toString());
        } else {
            j2 = j;
        }
        this.mMetricsLogger.write(new LogMaker(931).setType(4).setSubtype(this.mCode).addTaggedData(933, Integer.valueOf(i)).addTaggedData(932, Integer.valueOf(i2)));
        int i3 = i2 & 128;
        boolean z = i3 != 0;
        NavBarButtonEvent navBarButtonEvent2 = NavBarButtonEvent.NONE;
        if ((i != 1 || !this.mLongClicked) && ((i != 0 || z) && (i2 & 32) == 0)) {
            int i4 = this.mCode;
            if (i4 == 3) {
                navBarButtonEvent = z ? NavBarButtonEvent.NAVBAR_HOME_BUTTON_LONGPRESS : NavBarButtonEvent.NAVBAR_HOME_BUTTON_TAP;
                NavBarButtonClickLogger navBarButtonClickLogger = this.mNavBarButtonClickLogger;
                if (navBarButtonClickLogger != null) {
                    navBarButtonClickLogger.logHomeButtonClick();
                }
            } else if (i4 != 4) {
                navBarButtonEvent = i4 != 187 ? navBarButtonEvent2 : z ? NavBarButtonEvent.NAVBAR_OVERVIEW_BUTTON_LONGPRESS : NavBarButtonEvent.NAVBAR_OVERVIEW_BUTTON_TAP;
            } else {
                navBarButtonEvent = z ? NavBarButtonEvent.NAVBAR_BACK_BUTTON_LONGPRESS : NavBarButtonEvent.NAVBAR_BACK_BUTTON_TAP;
                NavBarButtonClickLogger navBarButtonClickLogger2 = this.mNavBarButtonClickLogger;
                if (navBarButtonClickLogger2 != null) {
                    navBarButtonClickLogger2.logBackButtonClick();
                }
            }
            if (navBarButtonEvent != navBarButtonEvent2) {
                this.mUiEventLogger.log(navBarButtonEvent);
            }
        }
        if (this.mCode == 4 && i2 != 128) {
            Log.i(TAG, "Back button event: " + KeyEvent.actionToString(i));
        }
        KeyEvent keyEvent = new KeyEvent(this.mDownTime, j2, i, this.mCode, i3 != 0 ? 1 : 0, 0, this.mKeyEventDeviceId, 0, getKeyButtonViewEx().getKeyEventFlags(i2 | 72, this.mCode), 257);
        int displayId = getDisplay() != null ? getDisplay().getDisplayId() : -1;
        if (displayId != -1) {
            keyEvent.setDisplayId(displayId);
        }
        KeyButtonView$$ExternalSyntheticLambda0 keyButtonView$$ExternalSyntheticLambda0 = new KeyButtonView$$ExternalSyntheticLambda0();
        keyButtonView$$ExternalSyntheticLambda0.f$0 = this;
        keyButtonView$$ExternalSyntheticLambda0.f$1 = keyEvent;
        VarHandle.storeStoreFence();
        getKeyButtonViewEx().getGestureUIHandler().post(keyButtonView$$ExternalSyntheticLambda0);
        int i5 = this.mCode;
        if ((i5 == 4 || i5 == 3) && i == 1 && (i2 & 32) == 0) {
            getKeyButtonViewEx().disableCameraPreview();
        }
    }

    public void setCode(int i) {
        this.mCode = i;
    }

    @Override // com.android.systemui.navigationbar.views.buttons.ButtonInterface
    public void setDarkIntensity(float f) {
        this.mDarkIntensity = f;
        Drawable drawable = getDrawable();
        if (drawable != null) {
            ((KeyButtonDrawable) drawable).setDarkIntensity(f);
            invalidate();
        }
        this.mRipple.setDarkIntensity(f);
    }

    @Override // com.android.systemui.navigationbar.views.buttons.ButtonInterface
    public void setDelayTouchFeedback(boolean z) {
        this.mRipple.setDelayTouchFeedback(z);
    }

    @Override // android.widget.ImageView, com.android.systemui.navigationbar.views.buttons.ButtonInterface
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        if (drawable == null) {
            return;
        }
        KeyButtonDrawable keyButtonDrawable = (KeyButtonDrawable) drawable;
        keyButtonDrawable.setDarkIntensity(this.mDarkIntensity);
        keyButtonDrawable.mState.getClass();
        this.mHasOvalBg = false;
        KeyButtonRipple keyButtonRipple = this.mRipple;
        keyButtonDrawable.mState.getClass();
        keyButtonRipple.setType(KeyButtonRipple.Type.ROUNDED_RECT);
    }

    public void setNavBarButtonClickLogger(NavBarButtonClickLogger navBarButtonClickLogger) {
        this.mNavBarButtonClickLogger = navBarButtonClickLogger;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.mOnClickListener = onClickListener;
    }

    public void setOnRippleInvisibleRunnable(Runnable runnable) {
        this.mRipple.setOnInvisibleRunnable(runnable);
    }

    @Override // com.android.systemui.navigationbar.views.buttons.ButtonInterface
    public void setVertical(boolean z) {
    }

    public KeyButtonView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, InputManagerGlobal.getInstance(), new UiEventLoggerImpl());
    }

    public KeyButtonView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void sendEvent(int i, int i2) {
        sendEvent(i, i2, SystemClock.uptimeMillis());
    }
}
