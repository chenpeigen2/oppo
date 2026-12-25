package androidx.compose.ui.text.input;

import android.view.Choreographer;
import android.view.inputmethod.EditorInfo;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class TextInputServiceAndroid_androidKt {
    private static final String DEBUG_CLASS = "TextInputServiceAndroid";

    public static final Executor asExecutor(Choreographer choreographer) {
        TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda0 textInputServiceAndroid_androidKt$$ExternalSyntheticLambda0 = new TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda0();
        textInputServiceAndroid_androidKt$$ExternalSyntheticLambda0.f$0 = choreographer;
        VarHandle.storeStoreFence();
        return textInputServiceAndroid_androidKt$$ExternalSyntheticLambda0;
    }

    public static final void update(EditorInfo editorInfo, ImeOptions imeOptions, TextFieldValue textFieldValue) {
        String privateImeOptions;
        int iM4324getImeActioneUduSuo = imeOptions.m4324getImeActioneUduSuo();
        ImeAction.Companion companion = ImeAction.Companion;
        int i = 6;
        if (iM4324getImeActioneUduSuo == companion.m4313getDefaulteUduSuo()) {
            if (!imeOptions.getSingleLine()) {
                i = 0;
            }
        } else if (iM4324getImeActioneUduSuo == companion.m4317getNoneeUduSuo()) {
            i = 1;
        } else if (iM4324getImeActioneUduSuo == companion.m4315getGoeUduSuo()) {
            i = 2;
        } else if (iM4324getImeActioneUduSuo == companion.m4316getNexteUduSuo()) {
            i = 5;
        } else if (iM4324getImeActioneUduSuo == companion.m4318getPreviouseUduSuo()) {
            i = 7;
        } else if (iM4324getImeActioneUduSuo == companion.m4319getSearcheUduSuo()) {
            i = 3;
        } else if (iM4324getImeActioneUduSuo == companion.m4320getSendeUduSuo()) {
            i = 4;
        } else if (iM4324getImeActioneUduSuo != companion.m4314getDoneeUduSuo()) {
            Path$$ExternalSyntheticBUOutline0.m$1("invalid ImeAction");
            return;
        }
        editorInfo.imeOptions = i;
        PlatformImeOptions platformImeOptions = imeOptions.getPlatformImeOptions();
        if (platformImeOptions != null && (privateImeOptions = platformImeOptions.getPrivateImeOptions()) != null) {
            editorInfo.privateImeOptions = privateImeOptions;
        }
        int iM4325getKeyboardTypePjHm6EE = imeOptions.m4325getKeyboardTypePjHm6EE();
        KeyboardType.Companion companion2 = KeyboardType.Companion;
        if (iM4325getKeyboardTypePjHm6EE == companion2.m4355getTextPjHm6EE()) {
            editorInfo.inputType = 1;
        } else if (iM4325getKeyboardTypePjHm6EE == companion2.m4348getAsciiPjHm6EE()) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions |= Integer.MIN_VALUE;
        } else if (iM4325getKeyboardTypePjHm6EE == companion2.m4351getNumberPjHm6EE()) {
            editorInfo.inputType = 2;
        } else if (iM4325getKeyboardTypePjHm6EE == companion2.m4354getPhonePjHm6EE()) {
            editorInfo.inputType = 3;
        } else if (iM4325getKeyboardTypePjHm6EE == companion2.m4357getUriPjHm6EE()) {
            editorInfo.inputType = 17;
        } else if (iM4325getKeyboardTypePjHm6EE == companion2.m4350getEmailPjHm6EE()) {
            editorInfo.inputType = 33;
        } else if (iM4325getKeyboardTypePjHm6EE == companion2.m4353getPasswordPjHm6EE()) {
            editorInfo.inputType = 129;
        } else if (iM4325getKeyboardTypePjHm6EE == companion2.m4352getNumberPasswordPjHm6EE()) {
            editorInfo.inputType = 18;
        } else {
            if (iM4325getKeyboardTypePjHm6EE != companion2.m4349getDecimalPjHm6EE()) {
                Path$$ExternalSyntheticBUOutline0.m$1("Invalid Keyboard Type");
                return;
            }
            editorInfo.inputType = 8194;
        }
        if (!imeOptions.getSingleLine()) {
            int i2 = editorInfo.inputType;
            if ((i2 & 1) == 1) {
                editorInfo.inputType = i2 | 131072;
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
        long jM4363getSelectiond9O1mEE = textFieldValue.m4363getSelectiond9O1mEE();
        TextRange.Companion companion4 = TextRange.Companion;
        editorInfo.initialSelStart = (int) (jM4363getSelectiond9O1mEE >> 32);
        editorInfo.initialSelEnd = (int) (textFieldValue.m4363getSelectiond9O1mEE() & 4294967295L);
        editorInfo.setInitialSurroundingSubText(textFieldValue.getText(), 0);
        editorInfo.imeOptions |= 33554432;
    }
}
