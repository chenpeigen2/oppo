package com.android.systemui.keyguard.ui.view;

import android.content.Context;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieTask;
import com.android.systemui.R;
import com.android.systemui.common.ui.view.TouchHandlingView;
import com.android.systemui.log.TouchHandlingViewLogger;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryIconView extends FrameLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    private AccessibilityHintType accessibilityHintType;
    private AnimatedStateListDrawable animatedIconDrawable;
    private final LottieDrawable aodFpDrawable;
    private final ImageView bgView;
    private final ImageView iconView;
    private final TouchHandlingView touchHandlingView;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AccessibilityHintType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AccessibilityHintType[] $VALUES;
        public static final AccessibilityHintType BOUNCER;
        public static final AccessibilityHintType ENTER;
        public static final AccessibilityHintType NONE;

        static {
            AccessibilityHintType accessibilityHintType = new AccessibilityHintType("NONE", 0);
            NONE = accessibilityHintType;
            AccessibilityHintType accessibilityHintType2 = new AccessibilityHintType("BOUNCER", 1);
            BOUNCER = accessibilityHintType2;
            AccessibilityHintType accessibilityHintType3 = new AccessibilityHintType("ENTER", 2);
            ENTER = accessibilityHintType3;
            AccessibilityHintType[] accessibilityHintTypeArr = {accessibilityHintType, accessibilityHintType2, accessibilityHintType3};
            $VALUES = accessibilityHintTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(accessibilityHintTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static AccessibilityHintType valueOf(String str) {
            return (AccessibilityHintType) Enum.valueOf(AccessibilityHintType.class, str);
        }

        public static AccessibilityHintType[] values() {
            return (AccessibilityHintType[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IconType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ IconType[] $VALUES;
        public static final IconType FINGERPRINT;
        public static final IconType LOCK;
        public static final IconType NONE;
        public static final IconType UNLOCK;
        private final int contentDescriptionResId;

        static {
            IconType iconType = new IconType("LOCK", 0, R.string.accessibility_lock_icon);
            LOCK = iconType;
            IconType iconType2 = new IconType("UNLOCK", 1, R.string.accessibility_unlock_button);
            UNLOCK = iconType2;
            IconType iconType3 = new IconType("FINGERPRINT", 2, R.string.accessibility_fingerprint_label);
            FINGERPRINT = iconType3;
            IconType iconType4 = new IconType("NONE", 3, -1);
            NONE = iconType4;
            IconType[] iconTypeArr = {iconType, iconType2, iconType3, iconType4};
            $VALUES = iconTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(iconTypeArr);
        }

        public IconType(String str, int i, int i2) {
            this.contentDescriptionResId = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static IconType valueOf(String str) {
            return (IconType) Enum.valueOf(IconType.class, str);
        }

        public static IconType[] values() {
            return (IconType[]) $VALUES.clone();
        }

        public final int getContentDescriptionResId() {
            return this.contentDescriptionResId;
        }
    }

    public DeviceEntryIconView(Context context, AttributeSet attributeSet, int i, TouchHandlingViewLogger touchHandlingViewLogger) {
        super(context, attributeSet, i);
        DeviceEntryIconView$$ExternalSyntheticLambda0 deviceEntryIconView$$ExternalSyntheticLambda0 = new DeviceEntryIconView$$ExternalSyntheticLambda0();
        deviceEntryIconView$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        TouchHandlingView touchHandlingView = new TouchHandlingView(context, attributeSet, deviceEntryIconView$$ExternalSyntheticLambda0, ViewConfiguration.get(context).getScaledTouchSlop(), touchHandlingViewLogger);
        this.touchHandlingView = touchHandlingView;
        ImageView imageView = new ImageView(context, attributeSet);
        imageView.setId(R.id.device_entry_icon_fg);
        this.iconView = imageView;
        ImageView imageView2 = new ImageView(context, attributeSet);
        imageView2.setId(R.id.device_entry_icon_bg);
        this.bgView = imageView2;
        LottieDrawable lottieDrawable = new LottieDrawable();
        this.aodFpDrawable = lottieDrawable;
        this.accessibilityHintType = AccessibilityHintType.NONE;
        AnimatedStateListDrawable animatedStateListDrawable = new AnimatedStateListDrawable();
        this.animatedIconDrawable = animatedStateListDrawable;
        IconType iconType = IconType.LOCK;
        int[] iconState = getIconState(iconType, false);
        Drawable drawable = getContext().getDrawable(R.drawable.ic_lock);
        drawable.getClass();
        animatedStateListDrawable.addState(iconState, drawable, R.id.locked);
        AnimatedStateListDrawable animatedStateListDrawable2 = this.animatedIconDrawable;
        IconType iconType2 = IconType.UNLOCK;
        int[] iconState2 = getIconState(iconType2, false);
        Drawable drawable2 = getContext().getDrawable(R.drawable.ic_unlocked);
        drawable2.getClass();
        animatedStateListDrawable2.addState(iconState2, drawable2, R.id.unlocked);
        AnimatedStateListDrawable animatedStateListDrawable3 = this.animatedIconDrawable;
        IconType iconType3 = IconType.FINGERPRINT;
        int[] iconState3 = getIconState(iconType3, false);
        Drawable drawable3 = getContext().getDrawable(R.drawable.ic_fingerprint);
        drawable3.getClass();
        animatedStateListDrawable3.addState(iconState3, drawable3, R.id.locked_fp);
        AnimatedStateListDrawable animatedStateListDrawable4 = this.animatedIconDrawable;
        int[] iconState4 = getIconState(iconType, true);
        Drawable drawable4 = getContext().getDrawable(R.drawable.ic_lock_aod);
        drawable4.getClass();
        animatedStateListDrawable4.addState(iconState4, drawable4, R.id.locked_aod);
        AnimatedStateListDrawable animatedStateListDrawable5 = this.animatedIconDrawable;
        int[] iconState5 = getIconState(iconType2, true);
        Drawable drawable5 = getContext().getDrawable(R.drawable.ic_unlocked_aod);
        drawable5.getClass();
        animatedStateListDrawable5.addState(iconState5, drawable5, R.id.unlocked_aod);
        LottieTask lottieTaskFromRawRes = LottieCompositionFactory.fromRawRes(R.raw.udfps_aod_fp, ((FrameLayout) this).mContext);
        DeviceEntryIconView$setupIconStates$1 deviceEntryIconView$setupIconStates$1 = new DeviceEntryIconView$setupIconStates$1();
        deviceEntryIconView$setupIconStates$1.this$0 = this;
        VarHandle.storeStoreFence();
        lottieTaskFromRawRes.addListener(deviceEntryIconView$setupIconStates$1);
        this.animatedIconDrawable.addState(getIconState(iconType3, true), lottieDrawable, R.id.udfps_aod_fp);
        AnimatedStateListDrawable animatedStateListDrawable6 = this.animatedIconDrawable;
        int[] iArr = StateSet.WILD_CARD;
        Drawable drawable6 = getContext().getDrawable(R.color.transparent);
        drawable6.getClass();
        animatedStateListDrawable6.addState(iArr, drawable6, R.id.no_icon);
        this.animatedIconDrawable.addTransition(R.id.locked_fp, R.id.unlocked, (AnimatedVectorDrawable) getContext().getDrawable(R.drawable.fp_to_unlock), false);
        this.animatedIconDrawable.addTransition(R.id.unlocked, R.id.locked_fp, (AnimatedVectorDrawable) getContext().getDrawable(R.drawable.unlock_to_fp), false);
        this.animatedIconDrawable.addTransition(R.id.locked_aod, R.id.locked, (AnimatedVectorDrawable) getContext().getDrawable(R.drawable.lock_aod_to_ls), false);
        this.animatedIconDrawable.addTransition(R.id.locked, R.id.locked_aod, (AnimatedVectorDrawable) getContext().getDrawable(R.drawable.lock_ls_to_aod), false);
        this.animatedIconDrawable.addTransition(R.id.unlocked_aod, R.id.unlocked, (AnimatedVectorDrawable) getContext().getDrawable(R.drawable.unlocked_aod_to_ls), false);
        this.animatedIconDrawable.addTransition(R.id.unlocked, R.id.unlocked_aod, (AnimatedVectorDrawable) getContext().getDrawable(R.drawable.unlocked_ls_to_aod), false);
        this.animatedIconDrawable.addTransition(R.id.locked, R.id.unlocked, (AnimatedVectorDrawable) getContext().getDrawable(R.drawable.lock_to_unlock), false);
        this.animatedIconDrawable.addTransition(R.id.unlocked, R.id.locked, (AnimatedVectorDrawable) getContext().getDrawable(R.drawable.unlocked_to_locked), false);
        this.animatedIconDrawable.addTransition(R.id.locked_fp, R.id.locked, (AnimatedVectorDrawable) getContext().getDrawable(R.drawable.fp_to_locked), false);
        this.animatedIconDrawable.addTransition(R.id.unlocked, R.id.locked_aod, (AnimatedVectorDrawable) getContext().getDrawable(R.drawable.unlocked_to_aod_lock), false);
        setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.systemui.keyguard.ui.view.DeviceEntryIconView$setupAccessibilityDelegate$1
            public final AccessibilityNodeInfo.AccessibilityAction accessibilityBouncerHint;
            public final AccessibilityNodeInfo.AccessibilityAction accessibilityEnterHint;

            {
                this.accessibilityBouncerHint = new AccessibilityNodeInfo.AccessibilityAction(16, this.this$0.getResources().getString(R.string.accessibility_bouncer));
                this.accessibilityEnterHint = new AccessibilityNodeInfo.AccessibilityAction(16, this.this$0.getResources().getString(R.string.accessibility_enter_hint));
            }

            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                int iOrdinal = this.this$0.getAccessibilityHintType().ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        accessibilityNodeInfo.addAction(this.accessibilityBouncerHint);
                    } else if (iOrdinal == 2) {
                        accessibilityNodeInfo.addAction(this.accessibilityEnterHint);
                    } else {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    }
                }
            }
        });
        imageView2.setImageDrawable(getContext().getDrawable(R.drawable.fingerprint_bg));
        addView(imageView2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView2.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        imageView2.setLayoutParams(layoutParams);
        imageView2.setAlpha(0.0f);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setImageDrawable(this.animatedIconDrawable);
        addView(imageView);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams2.height = -1;
        layoutParams2.width = -1;
        layoutParams2.gravity = 17;
        imageView.setLayoutParams(layoutParams2);
        addView(touchHandlingView);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) touchHandlingView.getLayoutParams();
        layoutParams3.height = -1;
        layoutParams3.width = -1;
        touchHandlingView.setLayoutParams(layoutParams3);
    }

    public final AccessibilityHintType getAccessibilityHintType() {
        return this.accessibilityHintType;
    }

    public final LottieDrawable getAodFpDrawable() {
        return this.aodFpDrawable;
    }

    public final ImageView getBgView() {
        return this.bgView;
    }

    public final int[] getIconState(IconType iconType, boolean z) {
        int[] iArr = new int[2];
        int iOrdinal = iconType.ordinal();
        if (iOrdinal == 0) {
            iArr[0] = 16842916;
        } else if (iOrdinal == 1) {
            iArr[0] = 16842918;
        } else {
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return StateSet.NOTHING;
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            iArr[0] = 16842917;
        }
        if (z) {
            iArr[1] = 16842915;
            return iArr;
        }
        iArr[1] = -16842915;
        return iArr;
    }

    public final ImageView getIconView() {
        return this.iconView;
    }

    public final TouchHandlingView getTouchHandlingView() {
        return this.touchHandlingView;
    }

    public final void setAccessibilityHintType(AccessibilityHintType accessibilityHintType) {
        this.accessibilityHintType = accessibilityHintType;
    }

    public DeviceEntryIconView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, null, 8);
    }

    public /* synthetic */ DeviceEntryIconView(Context context, AttributeSet attributeSet, int i, TouchHandlingViewLogger touchHandlingViewLogger, int i2) {
        this(context, attributeSet, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : touchHandlingViewLogger);
    }

    public DeviceEntryIconView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null, 12);
    }
}
