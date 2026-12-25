package com.oplus.systemui.keyboardshortcuts.view;

import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.preference.Preference;
import androidx.preference.PreferenceManager;
import androidx.preference.PreferenceScreen;
import com.android.systemui.R;
import com.coui.appcompat.preference.COUIMarkPreference;
import com.coui.appcompat.preference.COUIPreferenceFragment;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQuickKeyModeSwitchFragment extends COUIPreferenceFragment {
    private static final String ANDROID_PREFERENCE_KEY = "keyboard_shortcut_android_preference";
    public static final Companion Companion = new Companion();
    private static final String MAC_PREFERENCE_KEY = "keyboard_shortcut_mac_preference";
    private static final String TAG = "OplusQuickKeyModeSwitchFragment";
    private static final String WINDOWS_PREFERENCE_KEY = "keyboard_shortcut_windows_preference";
    private OnPrefClickListener clickListener;
    public boolean shouldSetDefaultModel = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnPrefClickListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyboardshortcuts.view.OplusQuickKeyModeSwitchFragment$onCreate$2, reason: invalid class name */
    public final class AnonymousClass2 implements Preference.OnPreferenceClickListener {
        public /* synthetic */ COUIMarkPreference $androidPreference;
        public /* synthetic */ COUIMarkPreference $macPreference;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ COUIMarkPreference $windowsPreference;
        public /* synthetic */ OplusQuickKeyModeSwitchFragment this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // androidx.preference.Preference.OnPreferenceClickListener
        public final void onPreferenceClick(Preference preference) {
            switch (this.$r8$classId) {
                case 0:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
                        Log.d("SystemUi--KeyBoard", "OplusQuickKeyModeSwitchFragment--> androidPreference OnClick");
                    }
                    this.$androidPreference.setChecked(true);
                    COUIMarkPreference cOUIMarkPreference = this.$windowsPreference;
                    if (cOUIMarkPreference != null) {
                        cOUIMarkPreference.setChecked(false);
                    }
                    COUIMarkPreference cOUIMarkPreference2 = this.$macPreference;
                    if (cOUIMarkPreference2 != null) {
                        cOUIMarkPreference2.setChecked(false);
                    }
                    this.this$0.deliverOnPrefClickedKey(0);
                    break;
                case 1:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
                        Log.d("SystemUi--KeyBoard", "OplusQuickKeyModeSwitchFragment--> windowsPreference OnClick");
                    }
                    COUIMarkPreference cOUIMarkPreference3 = this.$androidPreference;
                    if (cOUIMarkPreference3 != null) {
                        cOUIMarkPreference3.setChecked(false);
                    }
                    this.$windowsPreference.setChecked(true);
                    COUIMarkPreference cOUIMarkPreference4 = this.$macPreference;
                    if (cOUIMarkPreference4 != null) {
                        cOUIMarkPreference4.setChecked(false);
                    }
                    this.this$0.deliverOnPrefClickedKey(1);
                    break;
                default:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
                        Log.d("SystemUi--KeyBoard", "OplusQuickKeyModeSwitchFragment--> macPreference OnClick");
                    }
                    COUIMarkPreference cOUIMarkPreference5 = this.$androidPreference;
                    if (cOUIMarkPreference5 != null) {
                        cOUIMarkPreference5.setChecked(false);
                    }
                    COUIMarkPreference cOUIMarkPreference6 = this.$windowsPreference;
                    if (cOUIMarkPreference6 != null) {
                        cOUIMarkPreference6.setChecked(false);
                    }
                    this.$macPreference.setChecked(true);
                    this.this$0.deliverOnPrefClickedKey(2);
                    break;
            }
        }
    }

    public final void deliverOnPrefClickedKey(int i) {
        OnPrefClickListener onPrefClickListener = this.clickListener;
        if (onPrefClickListener != null) {
            ((OplusQuickKeyModeSwitchContainerFragment) onPrefClickListener).onPrefClicked(i);
        }
    }

    public final void initkeyboardCheckedState(String str, COUIMarkPreference cOUIMarkPreference, int i) {
        if (Intrinsics.areEqual(cOUIMarkPreference != null ? cOUIMarkPreference.getKey() : null, str)) {
            this.shouldSetDefaultModel = false;
            cOUIMarkPreference.setChecked(true);
            deliverOnPrefClickedKey(i);
        } else if (cOUIMarkPreference != null) {
            cOUIMarkPreference.setChecked(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ac  */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v7 */
    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r18) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyboardshortcuts.view.OplusQuickKeyModeSwitchFragment.onCreate(android.os.Bundle):void");
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
    public void onCreatePreferences(Bundle bundle, String str) throws Resources.NotFoundException {
        PreferenceManager preferenceManager = this.mPreferenceManager;
        if (preferenceManager == null) {
            a$$ExternalSyntheticBUOutline0.m("This should be called after super.onCreate.");
            return;
        }
        PreferenceScreen preferenceScreenInflateFromResource = preferenceManager.inflateFromResource(requireContext(), R.xml.keyboard_guide_page_preferences, null);
        PreferenceScreen preferenceScreen = preferenceScreenInflateFromResource;
        if (str != null) {
            Preference preferenceFindPreference = preferenceScreenInflateFromResource.findPreference(str);
            boolean z = preferenceFindPreference instanceof PreferenceScreen;
            preferenceScreen = preferenceFindPreference;
            if (!z) {
                Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Preference object with key ", str, " is not a PreferenceScreen"));
                return;
            }
        }
        setPreferenceScreen(preferenceScreen);
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.clickListener = null;
    }

    public final void setPrefClickListener(OnPrefClickListener onPrefClickListener) {
        this.clickListener = onPrefClickListener;
    }
}
