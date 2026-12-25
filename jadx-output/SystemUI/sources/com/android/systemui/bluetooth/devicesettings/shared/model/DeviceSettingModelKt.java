package com.android.systemui.bluetooth.devicesettings.shared.model;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingIcon;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class DeviceSettingModelKt {
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public static final Icon toSysUiIcon(DeviceSettingIcon deviceSettingIcon, Context context, ContentDescription contentDescription) {
        if (deviceSettingIcon instanceof DeviceSettingIcon.BitmapIcon) {
            return new Icon.Loaded(new BitmapDrawable(context.getResources(), ((DeviceSettingIcon.BitmapIcon) deviceSettingIcon).getBitmap()), contentDescription, (Integer) null, 12);
        }
        if (deviceSettingIcon instanceof DeviceSettingIcon.ResourceIcon) {
            return new Icon.Resource(((DeviceSettingIcon.ResourceIcon) deviceSettingIcon).getResId(), contentDescription);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
