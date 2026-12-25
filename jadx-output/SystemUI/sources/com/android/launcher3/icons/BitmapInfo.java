package com.android.launcher3.icons;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.launcher3.BadgeProvider;
import com.android.launcher3.icons.ClockDrawableWrapper;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;
import com.android.launcher3.icons.PlaceHolderDrawableDelegate;
import com.android.launcher3.icons.cache.CacheLookupFlag;
import com.android.launcher3.util.FlagOp;
import com.android.systemui.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BitmapInfo {
    public static final Companion Companion;
    public static final Bitmap LOW_RES_ICON;
    public static final BitmapInfo LOW_RES_INFO;
    public static final String TAG = "BitmapInfo";
    private final BitmapInfo badgeInfo;
    private final BadgeProvider badgeProvider;
    public final int color;
    private final IconShape defaultIconShape;
    private final FastBitmapDrawableDelegate.DelegateFactory delegateFactory;
    public final int flags;
    public final Bitmap icon;
    private final ThemedBitmap themedBitmap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final BitmapInfo fromBitmap(Bitmap bitmap) {
            return of(bitmap, 0, IconShape.EMPTY);
        }

        public final BitmapInfo of(Bitmap bitmap, int i, IconShape iconShape) {
            return new BitmapInfo(bitmap, i, 0, iconShape, 244);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Extender {
        BitmapInfo getUpdatedBitmapInfo(BitmapInfo bitmapInfo, BaseIconFactory baseIconFactory);
    }

    static {
        Companion companion = new Companion();
        Companion = companion;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ALPHA_8);
        LOW_RES_ICON = bitmapCreateBitmap;
        LOW_RES_INFO = companion.fromBitmap(bitmapCreateBitmap);
    }

    public /* synthetic */ BitmapInfo(Bitmap bitmap, int i, int i2, IconShape iconShape, int i3) {
        this(bitmap, i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? IconShape.EMPTY : iconShape, null, null, FastBitmapDrawableDelegate.SimpleDelegateFactory.INSTANCE, BadgeProvider.DefaultBadgeProvider.INSTANCE);
    }

    public static /* synthetic */ BitmapInfo copy$default(BitmapInfo bitmapInfo, int i, ThemedBitmap themedBitmap, BitmapInfo bitmapInfo2, ClockDrawableWrapper.ClockAnimationInfo clockAnimationInfo, BadgeProvider badgeProvider, int i2) {
        Bitmap bitmap = bitmapInfo.icon;
        int i3 = bitmapInfo.color;
        if ((i2 & 4) != 0) {
            i = bitmapInfo.flags;
        }
        int i4 = i;
        IconShape iconShape = bitmapInfo.defaultIconShape;
        if ((i2 & 16) != 0) {
            themedBitmap = bitmapInfo.themedBitmap;
        }
        ThemedBitmap themedBitmap2 = themedBitmap;
        if ((i2 & 32) != 0) {
            bitmapInfo2 = bitmapInfo.badgeInfo;
        }
        BitmapInfo bitmapInfo3 = bitmapInfo2;
        FastBitmapDrawableDelegate.DelegateFactory delegateFactory = clockAnimationInfo;
        if ((i2 & 64) != 0) {
            delegateFactory = bitmapInfo.delegateFactory;
        }
        FastBitmapDrawableDelegate.DelegateFactory delegateFactory2 = delegateFactory;
        if ((i2 & 128) != 0) {
            badgeProvider = bitmapInfo.badgeProvider;
        }
        return bitmapInfo.copy(bitmap, i3, i4, iconShape, themedBitmap2, bitmapInfo3, delegateFactory2, badgeProvider);
    }

    public static final BitmapInfo fromBitmap(Bitmap bitmap) {
        return Companion.fromBitmap(bitmap);
    }

    public static /* synthetic */ FastBitmapDrawable newIcon$default(BitmapInfo bitmapInfo, Context context, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return bitmapInfo.newIcon(context, i, null);
    }

    public static final BitmapInfo of(Bitmap bitmap, int i, IconShape iconShape) {
        return Companion.of(bitmap, i, iconShape);
    }

    public final Bitmap component1() {
        return this.icon;
    }

    public final IconShape component4() {
        return this.defaultIconShape;
    }

    public final ThemedBitmap component5() {
        return this.themedBitmap;
    }

    public final BitmapInfo component6() {
        return this.badgeInfo;
    }

    public final FastBitmapDrawableDelegate.DelegateFactory component7() {
        return this.delegateFactory;
    }

    public final BadgeProvider component8() {
        return this.badgeProvider;
    }

    public final BitmapInfo copy(Bitmap bitmap, int i, int i2, IconShape iconShape, ThemedBitmap themedBitmap, BitmapInfo bitmapInfo, FastBitmapDrawableDelegate.DelegateFactory delegateFactory, BadgeProvider badgeProvider) {
        return new BitmapInfo(bitmap, i, i2, iconShape, themedBitmap, bitmapInfo, delegateFactory, badgeProvider);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BitmapInfo)) {
            return false;
        }
        BitmapInfo bitmapInfo = (BitmapInfo) obj;
        return Intrinsics.areEqual(this.icon, bitmapInfo.icon) && this.color == bitmapInfo.color && this.flags == bitmapInfo.flags && Intrinsics.areEqual(this.defaultIconShape, bitmapInfo.defaultIconShape) && Intrinsics.areEqual(this.themedBitmap, bitmapInfo.themedBitmap) && Intrinsics.areEqual(this.badgeInfo, bitmapInfo.badgeInfo) && Intrinsics.areEqual(this.delegateFactory, bitmapInfo.delegateFactory) && Intrinsics.areEqual(this.badgeProvider, bitmapInfo.badgeProvider);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Drawable getBadgeDrawable(Context context, boolean z) {
        BadgeProvider.BadgeType badgeType;
        BitmapInfo bitmapInfo = this.badgeInfo;
        if (bitmapInfo != null) {
            return bitmapInfo.newIcon(context, z ? 1 : 0, null);
        }
        if (((z ? 1 : 0) & 4) == 0 && (badgeType = getBadgeType()) != null) {
            return this.badgeProvider.getDrawable(context, badgeType, z ? 1 : 0);
        }
        return null;
    }

    public final BitmapInfo getBadgeInfo() {
        return this.badgeInfo;
    }

    public final BadgeProvider getBadgeProvider() {
        return this.badgeProvider;
    }

    public final BadgeProvider.BadgeType getBadgeType() {
        int i = this.flags;
        if ((i & 2) != 0) {
            return BadgeProvider.BadgeType.INSTANT;
        }
        if ((i & 1) != 0) {
            return BadgeProvider.BadgeType.WORK;
        }
        if ((i & 4) != 0) {
            return BadgeProvider.BadgeType.CLONE;
        }
        if ((i & 8) != 0) {
            return BadgeProvider.BadgeType.PRIVATE;
        }
        if ((i & 32) != 0) {
            return BadgeProvider.BadgeType.SYSTEM_HEADLESS;
        }
        return null;
    }

    public final IconShape getDefaultIconShape() {
        return this.defaultIconShape;
    }

    public final FastBitmapDrawableDelegate.DelegateFactory getDelegateFactory() {
        return this.delegateFactory;
    }

    public final int getFlags() {
        return this.flags;
    }

    public final CacheLookupFlag getMatchingLookupFlag() {
        return CacheLookupFlag.DEFAULT_LOOKUP_FLAG.withUseLowRes(Intrinsics.areEqual(LOW_RES_ICON, this.icon)).withThemeIcon(this.themedBitmap != null);
    }

    public final ThemedBitmap getThemedBitmap() {
        return this.themedBitmap;
    }

    public final int hashCode() {
        int iHashCode = (this.defaultIconShape.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.flags, MonoSpline$$ExternalSyntheticOutline0.m(this.color, this.icon.hashCode() * 31, 31), 31)) * 31;
        ThemedBitmap themedBitmap = this.themedBitmap;
        int iHashCode2 = (iHashCode + (themedBitmap == null ? 0 : themedBitmap.hashCode())) * 31;
        BitmapInfo bitmapInfo = this.badgeInfo;
        int iHashCode3 = bitmapInfo != null ? bitmapInfo.hashCode() : 0;
        return this.badgeProvider.hashCode() + ((this.delegateFactory.hashCode() + ((iHashCode2 + iHashCode3) * 31)) * 31);
    }

    public final FastBitmapDrawable newIcon(Context context, int i, IconShape iconShape) {
        ThemedBitmap themedBitmap;
        BadgeProvider.BadgeType badgeType;
        IconShape iconShape2 = iconShape == null ? this.defaultIconShape : iconShape;
        FastBitmapDrawableDelegate.DelegateFactory placeHolderDelegateFactory = getMatchingLookupFlag().hasFlag(1) ? new PlaceHolderDrawableDelegate.PlaceHolderDelegateFactory(context) : ((i & 1) == 0 || (themedBitmap = this.themedBitmap) == null || themedBitmap == ThemedBitmap.NOT_SUPPORTED) ? this.delegateFactory : themedBitmap.newDelegateFactory(this, context);
        float f = GraphicsUtils.getFloat(context, R.attr.disabledIconAlpha, 1.0f);
        int i2 = iconShape != null ? i | 8 : i;
        Drawable drawable = null;
        if ((i & 2) == 0) {
            BitmapInfo bitmapInfo = this.badgeInfo;
            if (bitmapInfo != null) {
                drawable = bitmapInfo.newIcon(context, i, null);
            } else if ((i & 4) == 0 && (badgeType = getBadgeType()) != null) {
                drawable = this.badgeProvider.getDrawable(context, badgeType, i);
            }
        }
        return new FastBitmapDrawable(this, iconShape2, placeHolderDelegateFactory, i2, f, drawable);
    }

    public String toString() {
        return "BitmapInfo(icon=" + this.icon + ", color=" + this.color + ", flags=" + this.flags + ", defaultIconShape=" + this.defaultIconShape + ", themedBitmap=" + this.themedBitmap + ", badgeInfo=" + this.badgeInfo + ", delegateFactory=" + this.delegateFactory + ", badgeProvider=" + this.badgeProvider + ")";
    }

    public final BitmapInfo withBadgeInfo(BitmapInfo bitmapInfo) {
        return copy$default(this, 0, null, bitmapInfo, null, null, 223);
    }

    public final BitmapInfo withFlags(FlagOp flagOp) {
        return flagOp == FlagOp.NO_OP ? this : copy$default(this, flagOp.apply(this.flags), null, null, null, null, 251);
    }

    public BitmapInfo(Bitmap bitmap, int i, int i2, IconShape iconShape, ThemedBitmap themedBitmap, BitmapInfo bitmapInfo, FastBitmapDrawableDelegate.DelegateFactory delegateFactory, BadgeProvider badgeProvider) {
        this.icon = bitmap;
        this.color = i;
        this.flags = i2;
        this.defaultIconShape = iconShape;
        this.themedBitmap = themedBitmap;
        this.badgeInfo = bitmapInfo;
        this.delegateFactory = delegateFactory;
        this.badgeProvider = badgeProvider;
    }

    public final FastBitmapDrawable newIcon(Context context, int i) {
        return newIcon$default(this, context, i, 4);
    }

    public final FastBitmapDrawable newIcon(Context context) {
        return newIcon$default(this, context, 0, 6);
    }
}
