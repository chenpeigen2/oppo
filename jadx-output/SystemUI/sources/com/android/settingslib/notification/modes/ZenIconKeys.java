package com.android.settingslib.notification.modes;

import com.android.settingslib.notification.modes.ZenIcon;
import com.android.systemui.R;
import com.google.common.collect.ImmutableMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ZenIconKeys {
    public static final ZenIcon.Key MANUAL_DND = ZenIcon.Key.forSystemResource(R.drawable.ic_zen_mode_type_special_dnd);
    public static final ZenIcon.Key IMPLICIT_MODE_DEFAULT = ZenIcon.Key.forSystemResource(R.drawable.ic_zen_mode_type_special_dnd);
    public static final ImmutableMap TYPE_DEFAULTS = ImmutableMap.of(ZenIcon.Key.forSystemResource(R.drawable.ic_zen_mode_type_special_dnd), ZenIcon.Key.forSystemResource(R.drawable.ic_zen_mode_type_other), ZenIcon.Key.forSystemResource(R.drawable.ic_zen_mode_type_schedule_time), ZenIcon.Key.forSystemResource(R.drawable.ic_zen_mode_type_schedule_calendar), ZenIcon.Key.forSystemResource(R.drawable.ic_zen_mode_type_bedtime), ZenIcon.Key.forSystemResource(R.drawable.ic_zen_mode_type_driving), ZenIcon.Key.forSystemResource(R.drawable.ic_zen_mode_type_immersive), ZenIcon.Key.forSystemResource(R.drawable.ic_zen_mode_type_theater), ZenIcon.Key.forSystemResource(R.drawable.ic_zen_mode_type_managed));
    public static final ZenIcon.Key FOR_UNEXPECTED_TYPE = ZenIcon.Key.forSystemResource(R.drawable.ic_zen_mode_type_special_dnd);
}
