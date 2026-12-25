package com.android.systemui.topwindoweffects.data.repository;

import android.content.SharedPreferences;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import java.io.PrintWriter;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface InvocationEffectPreferences {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Config {
        public final long inwardsEffectDurationPadding;
        public final boolean isEnabled;
        public final long outwardsEffectDuration;

        public Config(long j, long j2, boolean z) {
            this.isEnabled = z;
            this.inwardsEffectDurationPadding = j;
            this.outwardsEffectDuration = j2;
        }

        public final Config copy(boolean z, long j, long j2) {
            return new Config(j, j2, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return this.isEnabled == config.isEnabled && this.inwardsEffectDurationPadding == config.inwardsEffectDurationPadding && this.outwardsEffectDuration == config.outwardsEffectDuration;
        }

        public final long getInwardsEffectDurationPadding() {
            return this.inwardsEffectDurationPadding;
        }

        public final long getOutwardsEffectDuration() {
            return this.outwardsEffectDuration;
        }

        public final int hashCode() {
            return Long.hashCode(this.outwardsEffectDuration) + ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isEnabled) * 31, 31, this.inwardsEffectDurationPadding);
        }

        public String toString() {
            return "Config(isEnabled=" + this.isEnabled + ", inwardsEffectDurationPadding=" + this.inwardsEffectDurationPadding + ", outwardsEffectDuration=" + this.outwardsEffectDuration + ")";
        }
    }

    void dump(PrintWriter printWriter, String[] strArr);

    long getInwardAnimationPaddingDurationMillis();

    long getOutwardAnimationDurationMillis();

    StateFlow isInvocationEffectEnabledByAssistant();

    void registerOnChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener);

    void setInvocationEffectConfig(Config config, boolean z);

    void unregisterOnChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener);
}
