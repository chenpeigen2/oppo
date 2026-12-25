package androidx.media3.common;

import android.media.AudioAttributes;
import android.os.Bundle;
import androidx.media3.common.util.Util;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AudioAttributes {
    public static final AudioAttributes DEFAULT;
    public static final String FIELD_ALLOWED_CAPTURE_POLICY;
    public static final String FIELD_CONTENT_TYPE;
    public static final String FIELD_FLAGS;
    public static final String FIELD_HAPTIC_CHANNELS_MUTED;
    public static final String FIELD_IS_CONTENT_SPATIALIZED;
    public static final String FIELD_SPATIALIZATION_BEHAVIOR;
    public static final String FIELD_USAGE;
    public int allowedCapturePolicy;
    public int contentType;
    public int flags;
    public boolean hapticChannelsMuted;
    public boolean isContentSpatialized;
    public android.media.AudioAttributes platformAudioAttributes;
    public int spatializationBehavior;
    public int usage;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AudioAttributesV21 {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public int contentType = 0;
        public int flags = 0;
        public int usage = 1;
        public int allowedCapturePolicy = 1;
        public int spatializationBehavior = 0;
        public boolean isContentSpatialized = false;
        public boolean hapticChannelsMuted = true;

        public final AudioAttributes build() {
            int i = this.contentType;
            int i2 = this.flags;
            int i3 = this.usage;
            int i4 = this.allowedCapturePolicy;
            int i5 = this.spatializationBehavior;
            boolean z = this.isContentSpatialized;
            boolean z2 = this.hapticChannelsMuted;
            AudioAttributes audioAttributes = new AudioAttributes();
            audioAttributes.contentType = i;
            audioAttributes.flags = i2;
            audioAttributes.usage = i3;
            audioAttributes.allowedCapturePolicy = i4;
            audioAttributes.spatializationBehavior = i5;
            audioAttributes.isContentSpatialized = z;
            audioAttributes.hapticChannelsMuted = z2;
            VarHandle.storeStoreFence();
            return audioAttributes;
        }

        public Builder setAllowedCapturePolicy(int i) {
            this.allowedCapturePolicy = i;
            return this;
        }

        public Builder setContentType(int i) {
            this.contentType = i;
            return this;
        }

        public Builder setFlags(int i) {
            this.flags = i;
            return this;
        }

        public Builder setHapticChannelsMuted(boolean z) {
            this.hapticChannelsMuted = z;
            return this;
        }

        public Builder setIsContentSpatialized(boolean z) {
            this.isContentSpatialized = z;
            return this;
        }

        public Builder setSpatializationBehavior(int i) {
            this.spatializationBehavior = i;
            return this;
        }

        public Builder setUsage(int i) {
            this.usage = i;
            return this;
        }
    }

    static {
        AudioAttributes audioAttributes = new AudioAttributes();
        audioAttributes.contentType = 0;
        audioAttributes.flags = 0;
        audioAttributes.usage = 1;
        audioAttributes.allowedCapturePolicy = 1;
        audioAttributes.spatializationBehavior = 0;
        audioAttributes.isContentSpatialized = false;
        audioAttributes.hapticChannelsMuted = true;
        VarHandle.storeStoreFence();
        DEFAULT = audioAttributes;
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_CONTENT_TYPE = Integer.toString(0, 36);
        FIELD_FLAGS = Integer.toString(1, 36);
        FIELD_USAGE = Integer.toString(2, 36);
        FIELD_ALLOWED_CAPTURE_POLICY = Integer.toString(3, 36);
        FIELD_SPATIALIZATION_BEHAVIOR = Integer.toString(4, 36);
        FIELD_IS_CONTENT_SPATIALIZED = Integer.toString(5, 36);
        FIELD_HAPTIC_CHANNELS_MUTED = Integer.toString(6, 36);
    }

    public static AudioAttributes fromBundle(Bundle bundle) {
        Builder builder = new Builder();
        String str = FIELD_CONTENT_TYPE;
        if (bundle.containsKey(str)) {
            builder.setContentType(bundle.getInt(str));
        }
        String str2 = FIELD_FLAGS;
        if (bundle.containsKey(str2)) {
            builder.setFlags(bundle.getInt(str2));
        }
        String str3 = FIELD_USAGE;
        if (bundle.containsKey(str3)) {
            builder.setUsage(bundle.getInt(str3));
        }
        String str4 = FIELD_ALLOWED_CAPTURE_POLICY;
        if (bundle.containsKey(str4)) {
            builder.setAllowedCapturePolicy(bundle.getInt(str4));
        }
        String str5 = FIELD_SPATIALIZATION_BEHAVIOR;
        if (bundle.containsKey(str5)) {
            builder.setSpatializationBehavior(bundle.getInt(str5));
        }
        String str6 = FIELD_IS_CONTENT_SPATIALIZED;
        if (bundle.containsKey(str6)) {
            builder.setIsContentSpatialized(bundle.getBoolean(str6));
        }
        String str7 = FIELD_HAPTIC_CHANNELS_MUTED;
        if (bundle.containsKey(str7)) {
            builder.setHapticChannelsMuted(bundle.getBoolean(str7));
        }
        return builder.build();
    }

    public static AudioAttributes fromPlatformAudioAttributes(android.media.AudioAttributes audioAttributes) {
        Builder usage = new Builder().setContentType(audioAttributes.getContentType()).setFlags(audioAttributes.getFlags()).setUsage(audioAttributes.getUsage());
        usage.setAllowedCapturePolicy(audioAttributes.getAllowedCapturePolicy());
        usage.setHapticChannelsMuted(audioAttributes.areHapticChannelsMuted());
        usage.setSpatializationBehavior(audioAttributes.getSpatializationBehavior());
        usage.setIsContentSpatialized(audioAttributes.isContentSpatialized());
        return usage.build();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && AudioAttributes.class == obj.getClass()) {
            AudioAttributes audioAttributes = (AudioAttributes) obj;
            if (this.contentType == audioAttributes.contentType && this.flags == audioAttributes.flags && this.usage == audioAttributes.usage && this.allowedCapturePolicy == audioAttributes.allowedCapturePolicy && this.spatializationBehavior == audioAttributes.spatializationBehavior && this.isContentSpatialized == audioAttributes.isContentSpatialized && this.hapticChannelsMuted == audioAttributes.hapticChannelsMuted) {
                return true;
            }
        }
        return false;
    }

    @Deprecated
    public AudioAttributesV21 getAudioAttributesV21() {
        getPlatformAudioAttributes();
        return new AudioAttributesV21();
    }

    public android.media.AudioAttributes getPlatformAudioAttributes() {
        if (this.platformAudioAttributes == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.contentType).setFlags(this.flags).setUsage(this.usage);
            usage.setAllowedCapturePolicy(this.allowedCapturePolicy);
            usage.setHapticChannelsMuted(this.hapticChannelsMuted);
            usage.setSpatializationBehavior(this.spatializationBehavior);
            usage.setIsContentSpatialized(this.isContentSpatialized);
            this.platformAudioAttributes = usage.build();
        }
        return this.platformAudioAttributes;
    }

    public int getStreamType() {
        if ((this.flags & 1) == 1) {
            return 1;
        }
        switch (this.usage) {
        }
        return 1;
    }

    public final int hashCode() {
        return ((((((((((((527 + this.contentType) * 31) + this.flags) * 31) + this.usage) * 31) + this.allowedCapturePolicy) * 31) + this.spatializationBehavior) * 31) + (this.isContentSpatialized ? 1 : 0)) * 31) + (this.hapticChannelsMuted ? 1 : 0);
    }
}
