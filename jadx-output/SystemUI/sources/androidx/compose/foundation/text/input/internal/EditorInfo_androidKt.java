package androidx.compose.foundation.text.input.internal;

import android.os.Bundle;
import android.view.inputmethod.EditorInfo;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import com.heytap.accessory.constant.FastPairConstants;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class EditorInfo_androidKt {
    /* renamed from: update-pLxbY9I, reason: not valid java name */
    public static final void m833updatepLxbY9I(EditorInfo editorInfo, CharSequence charSequence, long j, ImeOptions imeOptions, String[] strArr) {
        String privateImeOptions;
        int iM4324getImeActioneUduSuo = imeOptions.m4324getImeActioneUduSuo();
        ImeAction.Companion companion = ImeAction.Companion;
        int i = 3;
        int i2 = 6;
        if (iM4324getImeActioneUduSuo == companion.m4313getDefaulteUduSuo()) {
            if (!imeOptions.getSingleLine()) {
                i2 = 0;
            }
        } else if (iM4324getImeActioneUduSuo == companion.m4317getNoneeUduSuo()) {
            i2 = 1;
        } else if (iM4324getImeActioneUduSuo == companion.m4315getGoeUduSuo()) {
            i2 = 2;
        } else if (iM4324getImeActioneUduSuo == companion.m4316getNexteUduSuo()) {
            i2 = 5;
        } else if (iM4324getImeActioneUduSuo == companion.m4318getPreviouseUduSuo()) {
            i2 = 7;
        } else if (iM4324getImeActioneUduSuo == companion.m4319getSearcheUduSuo()) {
            i2 = 3;
        } else if (iM4324getImeActioneUduSuo == companion.m4320getSendeUduSuo()) {
            i2 = 4;
        } else if (iM4324getImeActioneUduSuo != companion.m4314getDoneeUduSuo()) {
            Path$$ExternalSyntheticBUOutline0.m$1("invalid ImeAction");
            return;
        }
        editorInfo.imeOptions = i2;
        PlatformImeOptions platformImeOptions = imeOptions.getPlatformImeOptions();
        if (platformImeOptions != null && (privateImeOptions = platformImeOptions.getPrivateImeOptions()) != null) {
            editorInfo.privateImeOptions = privateImeOptions;
        }
        LocaleListHelper.INSTANCE.setHintLocales(editorInfo, imeOptions.getHintLocales());
        int iM4325getKeyboardTypePjHm6EE = imeOptions.m4325getKeyboardTypePjHm6EE();
        KeyboardType.Companion companion2 = KeyboardType.Companion;
        if (iM4325getKeyboardTypePjHm6EE == companion2.m4355getTextPjHm6EE()) {
            i = 1;
        } else if (iM4325getKeyboardTypePjHm6EE == companion2.m4348getAsciiPjHm6EE()) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i = 1;
        } else if (iM4325getKeyboardTypePjHm6EE == companion2.m4351getNumberPjHm6EE()) {
            i = 2;
        } else if (iM4325getKeyboardTypePjHm6EE != companion2.m4354getPhonePjHm6EE()) {
            if (iM4325getKeyboardTypePjHm6EE == companion2.m4357getUriPjHm6EE()) {
                i = 17;
            } else if (iM4325getKeyboardTypePjHm6EE == companion2.m4350getEmailPjHm6EE()) {
                i = 33;
            } else if (iM4325getKeyboardTypePjHm6EE == companion2.m4353getPasswordPjHm6EE()) {
                i = 129;
            } else if (iM4325getKeyboardTypePjHm6EE == companion2.m4352getNumberPasswordPjHm6EE()) {
                i = 18;
            } else {
                if (iM4325getKeyboardTypePjHm6EE != companion2.m4349getDecimalPjHm6EE()) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Invalid Keyboard Type");
                    return;
                }
                i = 8194;
            }
        }
        editorInfo.inputType = i;
        if (!imeOptions.getSingleLine()) {
            int i3 = editorInfo.inputType;
            if ((i3 & 1) == 1) {
                editorInfo.inputType = i3 | 131072;
                if (imeOptions.m4324getImeActioneUduSuo() == companion.m4313getDefaulteUduSuo()) {
                    editorInfo.imeOptions |= 1073741824;
                }
            }
        }
        if ((editorInfo.inputType & 1) == 1) {
            int iM4323getCapitalizationIUNYP9k = imeOptions.m4323getCapitalizationIUNYP9k();
            KeyboardCapitalization.Companion companion3 = KeyboardCapitalization.Companion;
            if (iM4323getCapitalizationIUNYP9k == companion3.m4332getCharactersIUNYP9k()) {
                editorInfo.inputType |= 4096;
            } else if (iM4323getCapitalizationIUNYP9k == companion3.m4336getWordsIUNYP9k()) {
                editorInfo.inputType |= 8192;
            } else if (iM4323getCapitalizationIUNYP9k == companion3.m4334getSentencesIUNYP9k()) {
                editorInfo.inputType |= FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR;
            }
            if (imeOptions.getAutoCorrect()) {
                editorInfo.inputType |= 32768;
            }
        }
        TextRange.Companion companion4 = TextRange.Companion;
        editorInfo.initialSelStart = (int) (j >> 32);
        editorInfo.initialSelEnd = (int) (j & 4294967295L);
        editorInfo.setInitialSurroundingSubText(charSequence, 0);
        if (strArr != null) {
            editorInfo.contentMimeTypes = strArr;
        }
        editorInfo.imeOptions |= 33554432;
        if (imeOptions.m4325getKeyboardTypePjHm6EE() == companion2.m4353getPasswordPjHm6EE() || imeOptions.m4325getKeyboardTypePjHm6EE() == companion2.m4352getNumberPasswordPjHm6EE()) {
            editorInfo.setStylusHandwritingEnabled(false);
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
            return;
        }
        editorInfo.setStylusHandwritingEnabled(true);
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
        EditorInfoApi34.INSTANCE.setHandwritingGestures(editorInfo);
    }
}
