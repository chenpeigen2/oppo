package com.oplus.systemui.notification.envelope.proxy;

import android.content.Context;
import android.util.ArraySet;
import com.oplus.systemui.common.backuprestore.proxy.AbsBackupRestoreProxy;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class EnvelopeBackupRestoreProxy extends AbsBackupRestoreProxy {
    @Override // com.oplus.systemui.common.backuprestore.proxy.AbsBackupRestoreProxy
    public final ArraySet loadKeys(Context context) {
        ArraySet arraySet = new ArraySet();
        arraySet.add("envelope_assistant_enable");
        arraySet.add("envelope_notice_sound_enable");
        arraySet.add("envelope_auto_open");
        arraySet.add("envelope_count");
        return arraySet;
    }

    @Override // com.oplus.systemui.common.backuprestore.proxy.AbsBackupRestoreProxy
    public final HashMap onBackup(Context context) {
        HashMap map = new HashMap();
        String string = Integer.toString(AbsSettingsValueProxy.getSecureIntValue(context, "envelope_assistant_enable", 1));
        String string2 = Integer.toString(AbsSettingsValueProxy.getSecureIntValue(context, "envelope_notice_sound_enable", 1));
        String string3 = Integer.toString(AbsSettingsValueProxy.getSecureIntValue(context, "envelope_auto_open", 0));
        String string4 = Integer.toString(AbsSettingsValueProxy.getSecureIntValue(context, "key_envelope_count", 0));
        map.put("envelope_assistant_enable", string);
        map.put("envelope_notice_sound_enable", string2);
        map.put("envelope_auto_open", string3);
        int i = context.getSharedPreferences("envelope_pre_key", 0).getInt("envelope_count_key", 0);
        if (context.getSharedPreferences("envelope_pre_key", 0).getInt("envelope_count_key", 0) != 0) {
            map.put("envelope_count", Integer.toString(i));
            return map;
        }
        map.put("envelope_count", string4);
        return map;
    }

    @Override // com.oplus.systemui.common.backuprestore.proxy.AbsBackupRestoreProxy
    public final void onRestore(Context context, HashMap map) {
        int safeIntValue = getSafeIntValue(map, "envelope_assistant_enable");
        int safeIntValue2 = getSafeIntValue(map, "envelope_notice_sound_enable");
        int safeIntValue3 = getSafeIntValue(map, "envelope_auto_open");
        int safeIntValue4 = getSafeIntValue(map, "envelope_count");
        if (safeIntValue != -1) {
            AbsSettingsValueProxy.setSecureIntValue(context, "envelope_assistant_enable", safeIntValue);
        }
        if (safeIntValue2 != -1) {
            AbsSettingsValueProxy.setSecureIntValue(context, "envelope_notice_sound_enable", safeIntValue2);
        }
        if (safeIntValue3 != -1) {
            AbsSettingsValueProxy.setSecureIntValue(context, "envelope_auto_open", safeIntValue3);
        }
        if (safeIntValue4 != -1) {
            AbsSettingsValueProxy.setSecureIntValue(context, "key_envelope_count", safeIntValue4);
        }
    }
}
