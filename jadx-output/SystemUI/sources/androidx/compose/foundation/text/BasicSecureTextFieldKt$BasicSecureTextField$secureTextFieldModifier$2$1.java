package androidx.compose.foundation.text;

import androidx.compose.ui.input.key.KeyEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$2$1 implements Function1 {
    public static final BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$2$1 INSTANCE = new BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$2$1();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyCommand keyCommandMo697mapZmokQxo = KeyMapping_androidKt.getPlatformDefaultKeyMapping().mo697mapZmokQxo(((KeyEvent) obj).m3704unboximpl());
        return Boolean.valueOf(keyCommandMo697mapZmokQxo == KeyCommand.COPY || keyCommandMo697mapZmokQxo == KeyCommand.CUT);
    }
}
