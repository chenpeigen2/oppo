package androidx.compose.foundation.text;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.intl.LocaleList;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class KeyboardOptions {
    public static final Companion Companion = new Companion();
    private static final KeyboardOptions Default;
    private static final KeyboardOptions SecureTextField;
    private final Boolean autoCorrectEnabled;
    public final int capitalization;
    private final LocaleList hintLocales;
    public final int imeAction;
    public final int keyboardType;
    private final PlatformImeOptions platformImeOptions;
    private final Boolean showKeyboardOnFocus;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getDefault$annotations() {
        }

        public static /* synthetic */ void getSecureTextField$foundation$annotations() {
        }

        public final KeyboardOptions getDefault() {
            return KeyboardOptions.Default;
        }

        public final KeyboardOptions getSecureTextField$foundation() {
            return KeyboardOptions.SecureTextField;
        }
    }

    static {
        int i = 0;
        Default = new KeyboardOptions(i, i, i, 127);
        SecureTextField = new KeyboardOptions(i, KeyboardType.Companion.m4353getPasswordPjHm6EE(), i, AFConstants.ACTION_DEVICE_RECONNECT);
    }

    public /* synthetic */ KeyboardOptions(int i, int i2, int i3, int i4) {
        this((i4 & 1) != 0 ? KeyboardCapitalization.Companion.m4335getUnspecifiedIUNYP9k() : i, (i4 & 2) != 0 ? null : Boolean.FALSE, (i4 & 4) != 0 ? KeyboardType.Companion.m4356getUnspecifiedPjHm6EE() : i2, (i4 & 8) != 0 ? ImeAction.Companion.m4321getUnspecifiedeUduSuo() : i3, null, null, null);
    }

    @Deprecated
    public static /* synthetic */ void getAutoCorrect$annotations() {
    }

    private final boolean getAutoCorrectOrDefault() {
        Boolean bool = this.autoCorrectEnabled;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* renamed from: getCapitalizationOrDefault-IUNYP9k, reason: not valid java name */
    private final int m734getCapitalizationOrDefaultIUNYP9k() {
        KeyboardCapitalization keyboardCapitalization = new KeyboardCapitalization();
        int i = this.capitalization;
        keyboardCapitalization.value = i;
        VarHandle.storeStoreFence();
        KeyboardCapitalization.Companion companion = KeyboardCapitalization.Companion;
        if (i == companion.m4335getUnspecifiedIUNYP9k()) {
            keyboardCapitalization = null;
        }
        return keyboardCapitalization != null ? keyboardCapitalization.value : companion.m4333getNoneIUNYP9k();
    }

    private final LocaleList getHintLocalesOrDefault() {
        LocaleList localeList = this.hintLocales;
        return localeList == null ? LocaleList.Companion.getEmpty() : localeList;
    }

    /* renamed from: getKeyboardTypeOrDefault-PjHm6EE, reason: not valid java name */
    private final int m735getKeyboardTypeOrDefaultPjHm6EE() {
        KeyboardType keyboardType = new KeyboardType();
        int i = this.keyboardType;
        keyboardType.value = i;
        VarHandle.storeStoreFence();
        KeyboardType.Companion companion = KeyboardType.Companion;
        if (i == companion.m4356getUnspecifiedPjHm6EE()) {
            keyboardType = null;
        }
        return keyboardType != null ? keyboardType.value : companion.m4355getTextPjHm6EE();
    }

    @Deprecated
    public static /* synthetic */ void getShouldShowKeyboardOnFocus$annotations() {
    }

    /* renamed from: copy-INvB4aQ, reason: not valid java name */
    public final KeyboardOptions m736copyINvB4aQ(int i, Boolean bool, int i2, int i3, PlatformImeOptions platformImeOptions, Boolean bool2, LocaleList localeList) {
        return new KeyboardOptions(i, bool, i2, i3, platformImeOptions, bool2, localeList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyboardOptions)) {
            return false;
        }
        KeyboardOptions keyboardOptions = (KeyboardOptions) obj;
        return this.capitalization == keyboardOptions.capitalization && Intrinsics.areEqual(this.autoCorrectEnabled, keyboardOptions.autoCorrectEnabled) && this.keyboardType == keyboardOptions.keyboardType && this.imeAction == keyboardOptions.imeAction && Intrinsics.areEqual(this.platformImeOptions, keyboardOptions.platformImeOptions) && Intrinsics.areEqual(this.showKeyboardOnFocus, keyboardOptions.showKeyboardOnFocus) && Intrinsics.areEqual(this.hintLocales, keyboardOptions.hintLocales);
    }

    public final KeyboardOptions fillUnspecifiedValuesWith$foundation(KeyboardOptions keyboardOptions) {
        if (keyboardOptions == null || keyboardOptions.isCompletelyUnspecified() || keyboardOptions.equals(this)) {
            return this;
        }
        if (isCompletelyUnspecified()) {
            return keyboardOptions;
        }
        KeyboardCapitalization keyboardCapitalization = new KeyboardCapitalization();
        int i = this.capitalization;
        keyboardCapitalization.value = i;
        VarHandle.storeStoreFence();
        if (i == KeyboardCapitalization.Companion.m4335getUnspecifiedIUNYP9k()) {
            keyboardCapitalization = null;
        }
        int i2 = keyboardCapitalization != null ? keyboardCapitalization.value : keyboardOptions.capitalization;
        Boolean bool = this.autoCorrectEnabled;
        if (bool == null) {
            bool = keyboardOptions.autoCorrectEnabled;
        }
        Boolean bool2 = bool;
        KeyboardType keyboardType = new KeyboardType();
        int i3 = this.keyboardType;
        keyboardType.value = i3;
        VarHandle.storeStoreFence();
        if (i3 == KeyboardType.Companion.m4356getUnspecifiedPjHm6EE()) {
            keyboardType = null;
        }
        int i4 = keyboardType != null ? keyboardType.value : keyboardOptions.keyboardType;
        ImeAction imeActionM4302boximpl = ImeAction.m4302boximpl(this.imeAction);
        ImeAction imeAction = imeActionM4302boximpl.value != ImeAction.Companion.m4321getUnspecifiedeUduSuo() ? imeActionM4302boximpl : null;
        int i5 = imeAction != null ? imeAction.value : keyboardOptions.imeAction;
        PlatformImeOptions platformImeOptions = this.platformImeOptions;
        if (platformImeOptions == null) {
            platformImeOptions = keyboardOptions.platformImeOptions;
        }
        PlatformImeOptions platformImeOptions2 = platformImeOptions;
        Boolean bool3 = this.showKeyboardOnFocus;
        if (bool3 == null) {
            bool3 = keyboardOptions.showKeyboardOnFocus;
        }
        Boolean bool4 = bool3;
        LocaleList localeList = this.hintLocales;
        if (localeList == null) {
            localeList = keyboardOptions.hintLocales;
        }
        return new KeyboardOptions(i2, bool2, i4, i5, platformImeOptions2, bool4, localeList);
    }

    public final boolean getAutoCorrect() {
        return getAutoCorrectOrDefault();
    }

    public final Boolean getAutoCorrectEnabled() {
        return this.autoCorrectEnabled;
    }

    /* renamed from: getCapitalization-IUNYP9k, reason: not valid java name */
    public final int m737getCapitalizationIUNYP9k() {
        return this.capitalization;
    }

    public final LocaleList getHintLocales() {
        return this.hintLocales;
    }

    /* renamed from: getImeAction-eUduSuo, reason: not valid java name */
    public final int m738getImeActioneUduSuo() {
        return this.imeAction;
    }

    /* renamed from: getImeActionOrDefault-eUduSuo$foundation, reason: not valid java name */
    public final int m739getImeActionOrDefaulteUduSuo$foundation() {
        ImeAction imeActionM4302boximpl = ImeAction.m4302boximpl(this.imeAction);
        int i = imeActionM4302boximpl.value;
        ImeAction.Companion companion = ImeAction.Companion;
        if (i == companion.m4321getUnspecifiedeUduSuo()) {
            imeActionM4302boximpl = null;
        }
        return imeActionM4302boximpl != null ? imeActionM4302boximpl.value : companion.m4313getDefaulteUduSuo();
    }

    /* renamed from: getKeyboardType-PjHm6EE, reason: not valid java name */
    public final int m740getKeyboardTypePjHm6EE() {
        return this.keyboardType;
    }

    public final PlatformImeOptions getPlatformImeOptions() {
        return this.platformImeOptions;
    }

    public final /* synthetic */ boolean getShouldShowKeyboardOnFocus() {
        Boolean bool = this.showKeyboardOnFocus;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final Boolean getShowKeyboardOnFocus() {
        return this.showKeyboardOnFocus;
    }

    public final boolean getShowKeyboardOnFocusOrDefault$foundation() {
        Boolean bool = this.showKeyboardOnFocus;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.capitalization) * 31;
        Boolean bool = this.autoCorrectEnabled;
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.imeAction, MonoSpline$$ExternalSyntheticOutline0.m(this.keyboardType, (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 31);
        PlatformImeOptions platformImeOptions = this.platformImeOptions;
        int iHashCode2 = (iM + (platformImeOptions != null ? platformImeOptions.hashCode() : 0)) * 31;
        Boolean bool2 = this.showKeyboardOnFocus;
        int iHashCode3 = (iHashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        LocaleList localeList = this.hintLocales;
        return iHashCode3 + (localeList != null ? localeList.hashCode() : 0);
    }

    public final boolean isCompletelyUnspecified() {
        if (this.capitalization != KeyboardCapitalization.Companion.m4335getUnspecifiedIUNYP9k() || this.autoCorrectEnabled != null) {
            return false;
        }
        if (this.keyboardType == KeyboardType.Companion.m4356getUnspecifiedPjHm6EE()) {
            return this.imeAction == ImeAction.Companion.m4321getUnspecifiedeUduSuo() && this.platformImeOptions == null && this.showKeyboardOnFocus == null && this.hintLocales == null;
        }
        return false;
    }

    public final KeyboardOptions merge(KeyboardOptions keyboardOptions) {
        KeyboardOptions keyboardOptionsFillUnspecifiedValuesWith$foundation;
        return (keyboardOptions == null || (keyboardOptionsFillUnspecifiedValuesWith$foundation = keyboardOptions.fillUnspecifiedValuesWith$foundation(this)) == null) ? this : keyboardOptionsFillUnspecifiedValuesWith$foundation;
    }

    public final ImeOptions toImeOptions$foundation(boolean z) {
        return new ImeOptions(z, m734getCapitalizationOrDefaultIUNYP9k(), getAutoCorrectOrDefault(), m735getKeyboardTypeOrDefaultPjHm6EE(), m739getImeActionOrDefaulteUduSuo$foundation(), this.platformImeOptions, getHintLocalesOrDefault());
    }

    public String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) KeyboardCapitalization.m4326toStringimpl(this.capitalization)) + ", autoCorrectEnabled=" + this.autoCorrectEnabled + ", keyboardType=" + ((Object) KeyboardType.m4337toStringimpl(this.keyboardType)) + ", imeAction=" + ((Object) ImeAction.m4303toStringimpl(this.imeAction)) + ", platformImeOptions=" + this.platformImeOptions + "showKeyboardOnFocus=" + this.showKeyboardOnFocus + ", hintLocales=" + this.hintLocales + ')';
    }

    public KeyboardOptions(int i, Boolean bool, int i2, int i3, PlatformImeOptions platformImeOptions, Boolean bool2, LocaleList localeList) {
        this.capitalization = i;
        this.autoCorrectEnabled = bool;
        this.keyboardType = i2;
        this.imeAction = i3;
        this.platformImeOptions = platformImeOptions;
        this.showKeyboardOnFocus = bool2;
        this.hintLocales = localeList;
    }
}
