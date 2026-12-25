package androidx.slice.core;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.slice.ArrayUtils;
import androidx.slice.Slice;
import androidx.slice.SliceItem;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliceActionImpl implements SliceAction {
    public final PendingIntent mAction;
    public final SliceItem mActionItem;
    public String mActionKey;
    public final ActionType mActionType;
    public CharSequence mContentDescription;
    public final long mDateTimeMillis;
    public final IconCompat mIcon;
    public final int mImageMode;
    public boolean mIsActivity;
    public boolean mIsChecked;
    public int mPriority;
    public final SliceItem mSliceItem;
    public final CharSequence mTitle;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ActionType {
        public static final /* synthetic */ ActionType[] $VALUES;
        public static final ActionType DATE_PICKER;
        public static final ActionType DEFAULT;
        public static final ActionType TIME_PICKER;
        public static final ActionType TOGGLE;

        static {
            ActionType actionType = new ActionType("DEFAULT", 0);
            DEFAULT = actionType;
            ActionType actionType2 = new ActionType("TOGGLE", 1);
            TOGGLE = actionType2;
            ActionType actionType3 = new ActionType("DATE_PICKER", 2);
            DATE_PICKER = actionType3;
            ActionType actionType4 = new ActionType("TIME_PICKER", 3);
            TIME_PICKER = actionType4;
            $VALUES = new ActionType[]{actionType, actionType2, actionType3, actionType4};
        }

        public static ActionType valueOf(String str) {
            return (ActionType) Enum.valueOf(ActionType.class, str);
        }

        public static ActionType[] values() {
            return (ActionType[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SliceActionImpl(androidx.slice.SliceItem r8) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slice.core.SliceActionImpl.<init>(androidx.slice.SliceItem):void");
    }

    public static int parseImageMode(SliceItem sliceItem) {
        if (ArrayUtils.contains(sliceItem.mHints, "show_label")) {
            return 6;
        }
        if (!ArrayUtils.contains(sliceItem.mHints, "no_tint")) {
            return 0;
        }
        boolean zContains = ArrayUtils.contains(sliceItem.mHints, "raw");
        String[] strArr = sliceItem.mHints;
        return zContains ? ArrayUtils.contains(strArr, "large") ? 4 : 3 : ArrayUtils.contains(strArr, "large") ? 2 : 1;
    }

    public final Slice.Builder buildSliceContent(Slice.Builder builder) {
        Slice.Builder builder2 = new Slice.Builder(builder);
        IconCompat iconCompat = this.mIcon;
        if (iconCompat != null) {
            int i = this.mImageMode;
            builder2.addIcon(iconCompat, (String) null, i == 6 ? new String[]{"show_label"} : i == 0 ? new String[0] : new String[]{"no_tint"});
        }
        CharSequence charSequence = this.mTitle;
        if (charSequence != null) {
            builder2.addText(charSequence, null, ItemInfo.KEY_TITLE);
        }
        CharSequence charSequence2 = this.mContentDescription;
        if (charSequence2 != null) {
            builder2.addText(charSequence2, "content_description", new String[0]);
        }
        long j = this.mDateTimeMillis;
        if (j != -1) {
            builder2.mItems.add(new SliceItem(Long.valueOf(j), "long", "millis", new String[0]));
        }
        if (this.mActionType == ActionType.TOGGLE && this.mIsChecked) {
            builder2.addHints("selected");
        }
        int i2 = this.mPriority;
        if (i2 != -1) {
            builder2.addInt(AFConstants.EXTRA_PRIORITY, i2, new String[0]);
        }
        String str = this.mActionKey;
        if (str != null) {
            builder2.addText(str, "action_key", new String[0]);
        }
        if (this.mIsActivity) {
            builder.addHints("activity");
        }
        return builder2;
    }

    @Override // androidx.slice.core.SliceAction
    public PendingIntent getAction() {
        PendingIntent pendingIntent = this.mAction;
        return pendingIntent != null ? pendingIntent : this.mActionItem.getAction();
    }

    public SliceItem getActionItem() {
        return this.mActionItem;
    }

    @Override // androidx.slice.core.SliceAction
    public CharSequence getContentDescription() {
        return this.mContentDescription;
    }

    @Override // androidx.slice.core.SliceAction
    public IconCompat getIcon() {
        return this.mIcon;
    }

    @Override // androidx.slice.core.SliceAction
    public int getImageMode() {
        return this.mImageMode;
    }

    @Override // androidx.slice.core.SliceAction
    public String getKey() {
        return this.mActionKey;
    }

    @Override // androidx.slice.core.SliceAction
    public int getPriority() {
        return this.mPriority;
    }

    public SliceItem getSliceItem() {
        return this.mSliceItem;
    }

    public String getSubtype() {
        int iOrdinal = this.mActionType.ordinal();
        if (iOrdinal == 1) {
            return "toggle";
        }
        if (iOrdinal == 2) {
            return "date_picker";
        }
        if (iOrdinal != 3) {
            return null;
        }
        return "time_picker";
    }

    @Override // androidx.slice.core.SliceAction
    public CharSequence getTitle() {
        return this.mTitle;
    }

    public final boolean isDefaultToggle() {
        return this.mActionType == ActionType.TOGGLE && this.mIcon == null;
    }

    @Override // androidx.slice.core.SliceAction
    public final boolean isToggle() {
        return this.mActionType == ActionType.TOGGLE;
    }

    public void setActivity(boolean z) {
        this.mIsActivity = z;
    }

    @Override // androidx.slice.core.SliceAction
    public SliceAction setContentDescription(CharSequence charSequence) {
        this.mContentDescription = charSequence;
        return this;
    }

    @Override // androidx.slice.core.SliceAction
    public SliceActionImpl setChecked(boolean z) {
        this.mIsChecked = z;
        return this;
    }

    @Override // androidx.slice.core.SliceAction
    public SliceActionImpl setKey(String str) {
        this.mActionKey = str;
        return this;
    }

    @Override // androidx.slice.core.SliceAction
    public SliceActionImpl setPriority(int i) {
        this.mPriority = i;
        return this;
    }

    public SliceActionImpl(PendingIntent pendingIntent, IconCompat iconCompat, int i, CharSequence charSequence) {
        this.mActionType = ActionType.DEFAULT;
        this.mPriority = -1;
        this.mDateTimeMillis = -1L;
        this.mAction = pendingIntent;
        this.mIcon = iconCompat;
        this.mTitle = charSequence;
        this.mImageMode = i;
    }
}
