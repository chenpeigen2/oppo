package com.android.systemui.tuner;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.android.systemui.R;
import com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor;
import com.android.systemui.tuner.ShortcutParser;
import com.android.systemui.tuner.TunerService;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class LockscreenFragment$$ExternalSyntheticLambda0 implements TunerService.Tunable {
    public /* synthetic */ LockscreenFragment f$0;
    public /* synthetic */ SwitchPreference f$1;
    public /* synthetic */ Preference f$2;

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) throws PackageManager.NameNotFoundException {
        ActivityInfo activityInfo;
        ShortcutParser.Shortcut next;
        LockscreenFragment lockscreenFragment = this.f$0;
        SwitchPreference switchPreference = this.f$1;
        Preference preference = this.f$2;
        int i = LockscreenFragment.$r8$clinit;
        switchPreference.setVisible(!TextUtils.isEmpty(str2));
        if (str2 == null) {
            preference.setSummary(R.string.lockscreen_none);
            return;
        }
        if (!str2.contains(KeyguardQuickAffordanceInteractor.DELIMITER)) {
            if (!str2.contains("/")) {
                preference.setSummary(R.string.lockscreen_none);
                return;
            }
            try {
                activityInfo = lockscreenFragment.getContext().getPackageManager().getActivityInfo(ComponentName.unflattenFromString(str2), 0);
            } catch (PackageManager.NameNotFoundException unused) {
                activityInfo = null;
            }
            preference.setSummary(activityInfo != null ? activityInfo.loadLabel(lockscreenFragment.getContext().getPackageManager()) : null);
            return;
        }
        Context context = lockscreenFragment.getContext();
        String[] strArrSplit = str2.split(KeyguardQuickAffordanceInteractor.DELIMITER);
        try {
            Iterator<ShortcutParser.Shortcut> it = new ShortcutParser(context, new ComponentName(strArrSplit[0], strArrSplit[1])).getShortcuts().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next.id.equals(strArrSplit[2])) {
                    break;
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        next = null;
        preference.setSummary(next != null ? next.label : null);
    }
}
