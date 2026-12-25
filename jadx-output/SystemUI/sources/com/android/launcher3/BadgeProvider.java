package com.android.launcher3;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.UserBadgeDrawable;
import com.android.launcher3.icons.mono.ColorList;
import com.android.systemui.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface BadgeProvider {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BadgeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BadgeType[] $VALUES;
        public static final BadgeType CLONE;
        public static final BadgeType INSTANT;
        public static final BadgeType PRIVATE;
        public static final BadgeType SYSTEM_HEADLESS;
        public static final BadgeType WORK;
        private final int colorRes;
        private final int drawableRes;
        private final String persistedName;

        static {
            BadgeType badgeType = new BadgeType("WORK", 0, "work", R.drawable.ic_work_app_badge, R.color.badge_tint_work);
            WORK = badgeType;
            BadgeType badgeType2 = new BadgeType("CLONE", 1, "clone", R.drawable.ic_clone_app_badge, R.color.badge_tint_clone);
            CLONE = badgeType2;
            BadgeType badgeType3 = new BadgeType("PRIVATE", 2, "private", R.drawable.ic_private_profile_app_badge, R.color.badge_tint_private);
            PRIVATE = badgeType3;
            BadgeType badgeType4 = new BadgeType("SYSTEM_HEADLESS", 3, "system_headless", R.drawable.ic_system_headless_app_badge, R.color.badge_tint_system_headless);
            SYSTEM_HEADLESS = badgeType4;
            BadgeType badgeType5 = new BadgeType("INSTANT", 4, "instant", R.drawable.ic_instant_app_badge, R.color.badge_tint_instant);
            INSTANT = badgeType5;
            BadgeType[] badgeTypeArr = {badgeType, badgeType2, badgeType3, badgeType4, badgeType5};
            $VALUES = badgeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(badgeTypeArr);
        }

        public BadgeType(String str, int i, String str2, int i2, int i3) {
            this.persistedName = str2;
            this.drawableRes = i2;
            this.colorRes = i3;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static BadgeType valueOf(String str) {
            return (BadgeType) Enum.valueOf(BadgeType.class, str);
        }

        public static BadgeType[] values() {
            return (BadgeType[]) $VALUES.clone();
        }

        public final int getColorRes() {
            return this.colorRes;
        }

        public final int getDrawableRes() {
            return this.drawableRes;
        }

        public final String getPersistedName() {
            return this.persistedName;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ColoredBadgeProvider implements BadgeProvider {
        private final Function1 colorProvider;

        public ColoredBadgeProvider(Function1 function1) {
            this.colorProvider = function1;
        }

        public final Function1 getColorProvider() {
            return this.colorProvider;
        }

        @Override // com.android.launcher3.BadgeProvider
        public Drawable getDrawable(Context context, BadgeType badgeType, int i) {
            ColorList colorList = (ColorList) this.colorProvider.invoke(context);
            return badgeType == BadgeType.SYSTEM_HEADLESS ? new UserBadgeDrawable(context.getDrawable(badgeType.getDrawableRes()), colorList.getBadgeForegroundColor(), colorList.getBadgeBackgroundColor()) : new UserBadgeDrawable(context.getDrawable(badgeType.getDrawableRes()), colorList.getBadgeBackgroundColor(), colorList.getBadgeForegroundColor());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultBadgeProvider implements BadgeProvider {
        public static final DefaultBadgeProvider INSTANCE = new DefaultBadgeProvider();

        @Override // com.android.launcher3.BadgeProvider
        public Drawable getDrawable(Context context, BadgeType badgeType, int i) {
            BitmapInfo.Companion companion = BitmapInfo.Companion;
            return (i & 1) != 0 ? new UserBadgeDrawable(context.getDrawable(badgeType.getDrawableRes()), context.getColor(R.color.themed_badge_icon_background_color), context.getColor(R.color.themed_badge_icon_color)) : badgeType == BadgeType.SYSTEM_HEADLESS ? new UserBadgeDrawable(context.getDrawable(badgeType.getDrawableRes()), context.getColor(badgeType.getColorRes()), -1) : new UserBadgeDrawable(context.getDrawable(badgeType.getDrawableRes()), -1, context.getColor(badgeType.getColorRes()));
        }
    }

    Drawable getDrawable(Context context, BadgeType badgeType, int i);
}
