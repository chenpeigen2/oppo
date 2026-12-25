package androidx.media3.session;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Player;
import androidx.media3.common.Rating;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.ImmutableIntArray;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CommandButton {
    public static final String FIELD_DISPLAY_NAME;
    public static final String FIELD_ENABLED;
    public static final String FIELD_EXTRAS;
    public static final String FIELD_ICON;
    public static final String FIELD_ICON_RES_ID;
    public static final String FIELD_ICON_URI;
    public static final String FIELD_PARAMETER;
    public static final String FIELD_PLAYER_COMMAND;
    public static final String FIELD_SESSION_COMMAND;
    public static final String FIELD_SLOTS;
    public final CharSequence displayName;
    public final Bundle extras;
    public final int icon;
    public final int iconResId;
    public final Uri iconUri;
    public final boolean isEnabled;
    public final Object parameter;
    public final int playerCommand;
    public final SessionCommand sessionCommand;
    public final ImmutableIntArray slots;

    static {
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_SESSION_COMMAND = Integer.toString(0, 36);
        FIELD_PLAYER_COMMAND = Integer.toString(1, 36);
        FIELD_ICON_RES_ID = Integer.toString(2, 36);
        FIELD_DISPLAY_NAME = Integer.toString(3, 36);
        FIELD_EXTRAS = Integer.toString(4, 36);
        FIELD_ENABLED = Integer.toString(5, 36);
        FIELD_ICON_URI = Integer.toString(6, 36);
        FIELD_ICON = Integer.toString(7, 36);
        FIELD_SLOTS = Integer.toString(8, 36);
        FIELD_PARAMETER = Integer.toString(9, 36);
    }

    public CommandButton(SessionCommand sessionCommand, int i, int i2, int i3, Uri uri, CharSequence charSequence, Bundle bundle, boolean z, ImmutableIntArray immutableIntArray, Object obj) {
        this.sessionCommand = sessionCommand;
        this.playerCommand = i;
        this.icon = i2;
        this.iconResId = i3;
        this.iconUri = uri;
        this.displayName = charSequence;
        this.extras = new Bundle(bundle);
        this.isEnabled = z;
        this.slots = immutableIntArray;
        this.parameter = obj;
    }

    public static Object access$100(int i, Object obj) {
        if (obj == null) {
            return null;
        }
        switch (i) {
            case 1:
                if (obj instanceof Integer) {
                    obj = Long.valueOf(((Integer) obj).longValue());
                }
                Preconditions.checkArgument(obj instanceof Long, "Parameter has incorrect type.");
                break;
            case 2:
                Preconditions.checkArgument(obj instanceof Integer, "Parameter has incorrect type.");
                break;
            case 3:
                Preconditions.checkArgument(obj instanceof Boolean, "Parameter has incorrect type.");
                break;
            case 4:
                if (obj instanceof Double) {
                    obj = Float.valueOf(((Double) obj).floatValue());
                }
                Preconditions.checkArgument(obj instanceof Float, "Parameter has incorrect type.");
                break;
            case 5:
                Preconditions.checkArgument(obj instanceof Rating, "Parameter has incorrect type.");
                break;
            case 6:
                Preconditions.checkArgument(obj instanceof MediaItem, "Parameter has incorrect type.");
                break;
            case 7:
                Preconditions.checkArgument(obj instanceof MediaMetadata, "Parameter has incorrect type.");
                break;
            case 8:
                Preconditions.checkArgument(obj instanceof TrackSelectionParameters, "Parameter has incorrect type.");
                break;
        }
        return obj;
    }

    public static CommandButton convertFromPredefinedCustomCommand(SessionCommand sessionCommand) {
        boolean zStartsWith = sessionCommand.customAction.startsWith("androidx.media3.session.PLAYER_COMMAND_");
        String str = sessionCommand.customAction;
        if (!zStartsWith) {
            int i = Integer.parseInt(str.substring(40));
            Object parameterFromBundle = getParameterFromBundle(sessionCommand.customExtras, "androidx.media3.session.CUSTOM_COMMAND_PARAMETER", i == 40010 ? 5 : 0);
            Builder builder = new Builder();
            builder.setSessionCommand(new SessionCommand(i), parameterFromBundle);
            return builder.build();
        }
        int i2 = Integer.parseInt(str.substring(39));
        Object parameterFromBundle2 = getParameterFromBundle(sessionCommand.customExtras, "androidx.media3.session.CUSTOM_COMMAND_PARAMETER", getParameterTypeForPlayerCommand(i2));
        Builder builder2 = new Builder();
        Preconditions.checkArgument(builder2.sessionCommand == null, "sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.");
        builder2.playerCommand = i2;
        builder2.parameter = access$100(getParameterTypeForPlayerCommand(i2), parameterFromBundle2);
        return builder2.build();
    }

    public static ImmutableList copyWithUnavailableButtonsDisabled(List list, SessionCommands sessionCommands, Player.Commands commands) {
        int i;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            CommandButton commandButton = (CommandButton) list.get(i2);
            SessionCommand sessionCommand = commandButton.sessionCommand;
            if ((sessionCommand == null || !sessionCommands.commands.contains(sessionCommand)) && ((i = commandButton.playerCommand) == -1 || !commands.contains(i))) {
                if (commandButton.isEnabled) {
                    commandButton = new CommandButton(commandButton.sessionCommand, commandButton.playerCommand, commandButton.icon, commandButton.iconResId, commandButton.iconUri, commandButton.displayName, new Bundle(commandButton.extras), false, commandButton.slots, commandButton.parameter);
                }
                builder.add$com$google$common$collect$ImmutableCollection$ArrayBasedBuilder(commandButton);
            } else {
                builder.add$com$google$common$collect$ImmutableCollection$ArrayBasedBuilder(commandButton);
            }
        }
        return builder.build();
    }

    public static CommandButton fromBundle(int i, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(FIELD_SESSION_COMMAND);
        SessionCommand sessionCommandFromBundle = bundle2 == null ? null : SessionCommand.fromBundle(bundle2);
        int i2 = bundle.getInt(FIELD_PLAYER_COMMAND, -1);
        int i3 = bundle.getInt(FIELD_ICON_RES_ID, 0);
        CharSequence charSequence = bundle.getCharSequence(FIELD_DISPLAY_NAME, "");
        Bundle bundleConvertToNullIfInvalid = Util.convertToNullIfInvalid(bundle.getBundle(FIELD_EXTRAS));
        boolean z = i < 3 || bundle.getBoolean(FIELD_ENABLED, true);
        Uri uri = (Uri) bundle.getParcelable(FIELD_ICON_URI);
        int i4 = bundle.getInt(FIELD_ICON, 0);
        int[] intArray = bundle.getIntArray(FIELD_SLOTS);
        Builder builder = new Builder(i4, i3);
        String str = FIELD_PARAMETER;
        if (sessionCommandFromBundle != null) {
            builder.setSessionCommand(sessionCommandFromBundle, getParameterFromBundle(bundle, str, sessionCommandFromBundle.commandCode == 40010 ? 5 : 0));
        }
        if (i2 != -1) {
            Object parameterFromBundle = getParameterFromBundle(bundle, str, getParameterTypeForPlayerCommand(i2));
            Preconditions.checkArgument(builder.sessionCommand == null, "sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.");
            builder.playerCommand = i2;
            builder.parameter = access$100(getParameterTypeForPlayerCommand(i2), parameterFromBundle);
        }
        if (uri != null && (Objects.equals(uri.getScheme(), "content") || Objects.equals(uri.getScheme(), "android.resource"))) {
            builder.setIconUri(uri);
        }
        Builder displayName = builder.setDisplayName(charSequence);
        if (bundleConvertToNullIfInvalid == null) {
            bundleConvertToNullIfInvalid = Bundle.EMPTY;
        }
        Builder enabled = displayName.setExtras(bundleConvertToNullIfInvalid).setEnabled(z);
        if (intArray == null) {
            intArray = new int[]{6};
        }
        return enabled.setSlots(intArray).build();
    }

    public static ImmutableList getMediaButtonPreferencesFromCustomLayout(List list, Player.Commands commands, Bundle bundle) {
        if (list.isEmpty()) {
            return ImmutableList.of();
        }
        boolean zContainsAny = commands.containsAny(7, 6);
        boolean zContainsAny2 = commands.containsAny(9, 8);
        boolean z = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
        boolean z2 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        int i = (zContainsAny || z) ? -1 : 0;
        int i2 = (zContainsAny2 || z2) ? -1 : i == 0 ? 1 : 0;
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (int i3 = 0; i3 < list.size(); i3++) {
            CommandButton commandButton = (CommandButton) list.get(i3);
            if (i3 == i) {
                if (i2 == -1) {
                    builder.add$com$google$common$collect$ImmutableCollection$ArrayBasedBuilder(commandButton.copyWithSlots(new ImmutableIntArray(new int[]{2, 6})));
                } else {
                    builder.add$com$google$common$collect$ImmutableCollection$ArrayBasedBuilder(commandButton.copyWithSlots(new ImmutableIntArray(new int[]{2, 3, 6})));
                }
            } else if (i3 == i2) {
                builder.add$com$google$common$collect$ImmutableCollection$ArrayBasedBuilder(commandButton.copyWithSlots(new ImmutableIntArray(new int[]{3, 6})));
            } else {
                builder.add$com$google$common$collect$ImmutableCollection$ArrayBasedBuilder(commandButton.copyWithSlots(new ImmutableIntArray(new int[]{6})));
            }
        }
        return builder.build();
    }

    public static Object getParameterFromBundle(Bundle bundle, String str, int i) {
        if (!bundle.containsKey(str)) {
            return null;
        }
        switch (i) {
            case 5:
                Bundle bundle2 = bundle.getBundle(str);
                bundle2.getClass();
                break;
            case 6:
                Bundle bundle3 = bundle.getBundle(str);
                bundle3.getClass();
                break;
            case 7:
                Bundle bundle4 = bundle.getBundle(str);
                bundle4.getClass();
                break;
            case 8:
                Bundle bundle5 = bundle.getBundle(str);
                bundle5.getClass();
                break;
        }
        return null;
    }

    public static int getParameterTypeForPlayerCommand(int i) {
        if (i == 1) {
            return 3;
        }
        if (i == 5) {
            return 1;
        }
        if (i == 10) {
            return 2;
        }
        if (i == 19) {
            return 7;
        }
        if (i == 24) {
            return 4;
        }
        if (i == 29) {
            return 8;
        }
        if (i == 31) {
            return 6;
        }
        switch (i) {
            case 13:
                return 4;
            case 14:
                return 3;
            case 15:
                return 2;
            default:
                return 0;
        }
    }

    public static boolean isPredefinedCustomCommandButtonCode(String str) {
        return str.startsWith("androidx.media3.session.PLAYER_COMMAND_") || str.startsWith("androidx.media3.session.SESSION_COMMAND_");
    }

    public final boolean canExecuteAction() {
        Object obj = this.parameter;
        SessionCommand sessionCommand = this.sessionCommand;
        if (sessionCommand != null) {
            int i = sessionCommand.commandCode;
            if (i != 0) {
                return i == 40010 && obj != null;
            }
            return true;
        }
        int i2 = this.playerCommand;
        if (i2 != 19) {
            if (i2 != 24) {
                if (i2 != 29 && i2 != 31) {
                    switch (i2) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 11:
                        case 12:
                        case 14:
                            break;
                        case 5:
                        case 10:
                        case 13:
                        case 15:
                            break;
                        default:
                            return false;
                    }
                }
            }
            return true;
        }
        return obj != null;
    }

    public final CommandButton convertToPredefinedCustomCommandButton(int i) {
        String str;
        SessionCommand sessionCommand = this.sessionCommand;
        if (sessionCommand != null && sessionCommand.commandCode == 0) {
            return copyWithSlots(new ImmutableIntArray(new int[]{i}));
        }
        Bundle bundle = Bundle.EMPTY;
        int i2 = this.playerCommand;
        Object obj = this.parameter;
        if (obj != null) {
            bundle = new Bundle();
            switch (sessionCommand != null ? sessionCommand.commandCode == 40010 ? 5 : 0 : getParameterTypeForPlayerCommand(i2)) {
                case 1:
                    bundle.putLong("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", ((Long) obj).longValue());
                    break;
                case 2:
                    bundle.putInt("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", ((Integer) obj).intValue());
                    break;
                case 3:
                    bundle.putBoolean("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", ((Boolean) obj).booleanValue());
                    break;
                case 4:
                    bundle.putFloat("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", ((Float) obj).floatValue());
                    break;
                case 5:
                    bundle.putBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", ((Rating) obj).toBundle());
                    break;
                case 6:
                    bundle.putBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", ((MediaItem) obj).toBundle(false));
                    break;
                case 7:
                    bundle.putBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", ((MediaMetadata) obj).toBundle());
                    break;
                case 8:
                    bundle.putBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", ((TrackSelectionParameters) obj).toBundle());
                    break;
            }
        }
        if (sessionCommand != null) {
            str = "androidx.media3.session.SESSION_COMMAND_" + sessionCommand.commandCode;
        } else {
            str = "androidx.media3.session.PLAYER_COMMAND_" + i2;
        }
        return new CommandButton(new SessionCommand(str, bundle), -1, this.icon, this.iconResId, this.iconUri, this.displayName, this.extras, this.isEnabled, new ImmutableIntArray(new int[]{i}), null);
    }

    public final CommandButton copyWithSlots(ImmutableIntArray immutableIntArray) {
        if (this.slots.equals(immutableIntArray)) {
            return this;
        }
        return new CommandButton(this.sessionCommand, this.playerCommand, this.icon, this.iconResId, this.iconUri, this.displayName, new Bundle(this.extras), this.isEnabled, immutableIntArray, this.parameter);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommandButton)) {
            return false;
        }
        CommandButton commandButton = (CommandButton) obj;
        return Objects.equals(this.sessionCommand, commandButton.sessionCommand) && this.playerCommand == commandButton.playerCommand && this.icon == commandButton.icon && this.iconResId == commandButton.iconResId && Objects.equals(this.iconUri, commandButton.iconUri) && TextUtils.equals(this.displayName, commandButton.displayName) && this.isEnabled == commandButton.isEnabled && this.slots.equals(commandButton.slots) && Objects.equals(this.parameter, commandButton.parameter);
    }

    public final int hashCode() {
        return Objects.hash(this.sessionCommand, Integer.valueOf(this.playerCommand), Integer.valueOf(this.icon), Integer.valueOf(this.iconResId), this.displayName, Boolean.valueOf(this.isEnabled), this.iconUri, this.slots, this.parameter);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public CharSequence displayName;
        public boolean enabled;
        public Bundle extras;
        public final int icon;
        public int iconResId;
        public Uri iconUri;
        public Object parameter;
        public int playerCommand;
        public SessionCommand sessionCommand;
        public ImmutableIntArray slots;

        public Builder(int i, int i2) {
            this.icon = i;
            this.iconResId = i2;
            this.displayName = "";
            this.extras = Bundle.EMPTY;
            this.playerCommand = -1;
            this.enabled = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:63:0x008f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final androidx.media3.session.CommandButton build() {
            /*
                r13 = this;
                androidx.media3.session.SessionCommand r0 = r13.sessionCommand
                r1 = 0
                r2 = 1
                if (r0 != 0) goto L8
                r0 = r2
                goto L9
            L8:
                r0 = r1
            L9:
                int r3 = r13.playerCommand
                r4 = -1
                if (r3 != r4) goto L10
                r3 = r2
                goto L11
            L10:
                r3 = r1
            L11:
                if (r0 == r3) goto L14
                r1 = r2
            L14:
                java.lang.String r0 = "Exactly one of sessionCommand and playerCommand should be set"
                com.google.common.base.Preconditions.checkState(r1, r0)
                com.google.common.primitives.ImmutableIntArray r0 = r13.slots
                if (r0 != 0) goto L9b
                int r0 = r13.playerCommand
                java.lang.String r1 = androidx.media3.session.CommandButton.FIELD_SESSION_COMMAND
                if (r0 == r2) goto L90
                r1 = 57399(0xe037, float:8.0433E-41)
                int r3 = r13.icon
                if (r3 == r1) goto L90
                r1 = 57396(0xe034, float:8.0429E-41)
                if (r3 != r1) goto L30
                goto L90
            L30:
                r1 = 11
                if (r0 == r1) goto L8f
                r1 = 7
                if (r0 == r1) goto L8f
                r2 = 6
                if (r0 == r2) goto L8f
                r1 = 57413(0xe045, float:8.0453E-41)
                if (r3 == r1) goto L8f
                r1 = 57376(0xe020, float:8.0401E-41)
                if (r3 == r1) goto L8f
                r1 = 57410(0xe042, float:8.0449E-41)
                if (r3 == r1) goto L8f
                r1 = 57435(0xe05b, float:8.0484E-41)
                if (r3 == r1) goto L8f
                r1 = 57433(0xe059, float:8.0481E-41)
                if (r3 == r1) goto L8f
                r1 = 1040473(0xfe059, float:1.458013E-39)
                if (r3 == r1) goto L8f
                r1 = 57434(0xe05a, float:8.0482E-41)
                if (r3 != r1) goto L5e
                goto L8f
            L5e:
                r1 = 12
                if (r0 == r1) goto L8d
                r1 = 9
                if (r0 == r1) goto L8d
                r1 = 8
                if (r0 == r1) goto L8d
                r0 = 57412(0xe044, float:8.0451E-41)
                if (r3 == r0) goto L8d
                r0 = 57375(0xe01f, float:8.04E-41)
                if (r3 == r0) goto L8d
                r0 = 63220(0xf6f4, float:8.859E-41)
                if (r3 == r0) goto L8d
                r0 = 57432(0xe058, float:8.048E-41)
                if (r3 == r0) goto L8d
                r0 = 57430(0xe056, float:8.0477E-41)
                if (r3 == r0) goto L8d
                r0 = 1040470(0xfe056, float:1.458009E-39)
                if (r3 == r0) goto L8d
                r0 = 57431(0xe057, float:8.0478E-41)
                if (r3 != r0) goto L90
            L8d:
                r2 = 3
                goto L90
            L8f:
                r2 = 2
            L90:
                com.google.common.primitives.ImmutableIntArray r0 = new com.google.common.primitives.ImmutableIntArray
                int[] r1 = new int[]{r2}
                r0.<init>(r1)
                r13.slots = r0
            L9b:
                androidx.media3.session.CommandButton r2 = new androidx.media3.session.CommandButton
                androidx.media3.session.SessionCommand r3 = r13.sessionCommand
                int r4 = r13.playerCommand
                int r6 = r13.iconResId
                android.net.Uri r7 = r13.iconUri
                java.lang.CharSequence r8 = r13.displayName
                android.os.Bundle r9 = r13.extras
                boolean r10 = r13.enabled
                com.google.common.primitives.ImmutableIntArray r11 = r13.slots
                java.lang.Object r12 = r13.parameter
                int r5 = r13.icon
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.session.CommandButton.Builder.build():androidx.media3.session.CommandButton");
        }

        public Builder setCustomIconResId(int i) {
            this.iconResId = i;
            return this;
        }

        public Builder setDisplayName(CharSequence charSequence) {
            this.displayName = charSequence;
            return this;
        }

        public Builder setEnabled(boolean z) {
            this.enabled = z;
            return this;
        }

        public Builder setExtras(Bundle bundle) {
            this.extras = new Bundle(bundle);
            return this;
        }

        @Deprecated
        public Builder setIconResId(int i) {
            return setCustomIconResId(i);
        }

        public Builder setIconUri(Uri uri) {
            Preconditions.checkArgument(Objects.equals(uri.getScheme(), "content") || Objects.equals(uri.getScheme(), "android.resource"), "Only content or resource Uris are supported for CommandButton");
            this.iconUri = uri;
            return this;
        }

        public Builder setPlayerCommand(int i) {
            Preconditions.checkArgument(this.sessionCommand == null, "sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.");
            this.playerCommand = i;
            this.parameter = null;
            return this;
        }

        public final void setSessionCommand(SessionCommand sessionCommand, Object obj) {
            Preconditions.checkArgument(this.playerCommand == -1, "playerCommands is already set. Only one of sessionCommand and playerCommand should be set.");
            this.sessionCommand = sessionCommand;
            int i = sessionCommand.commandCode;
            String str = CommandButton.FIELD_SESSION_COMMAND;
            this.parameter = CommandButton.access$100(i == 40010 ? 5 : 0, obj);
        }

        public Builder setSlots(int... iArr) {
            Preconditions.checkArgument(iArr.length != 0);
            ImmutableIntArray immutableIntArray = ImmutableIntArray.EMPTY;
            this.slots = iArr.length == 0 ? ImmutableIntArray.EMPTY : new ImmutableIntArray(Arrays.copyOf(iArr, iArr.length));
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder() {
            this(0, 0);
            String str = CommandButton.FIELD_SESSION_COMMAND;
        }

        public Builder setSessionCommand(SessionCommand sessionCommand) {
            sessionCommand.getClass();
            Preconditions.checkArgument(this.playerCommand == -1, "playerCommands is already set. Only one of sessionCommand and playerCommand should be set.");
            this.sessionCommand = sessionCommand;
            this.parameter = null;
            return this;
        }
    }
}
