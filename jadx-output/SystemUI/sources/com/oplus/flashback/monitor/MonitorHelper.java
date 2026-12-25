package com.oplus.flashback.monitor;

import com.oplus.flashback.model.data.ViewState;
import com.oplus.flashbackmsgsdk.ButtonMessage;
import com.oplus.flashbackmsgsdk.MessageStub;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MonitorHelper {
    public Map mMessageMap;

    public static boolean checkButtonBackgroundColor(ButtonMessage buttonMessage, ViewState viewState, int i, int i2) {
        HashMap<Integer, Integer> buttonBackgroundColors = buttonMessage.getButtonBackgroundColors();
        Integer num = buttonBackgroundColors != null ? buttonBackgroundColors.get(Integer.valueOf(i)) : null;
        if (num == null) {
            return false;
        }
        return num.intValue() == MessageUtils.getBackgroundColor(viewState, i2);
    }

    public static boolean checkButtonContent(ButtonMessage buttonMessage, ViewState viewState, int i, int i2) {
        String buttonContent;
        HashMap<Integer, String> buttonContents = buttonMessage.getButtonContents();
        String str = buttonContents != null ? buttonContents.get(Integer.valueOf(i)) : null;
        return (str == null || (buttonContent = MessageUtils.getButtonContent(viewState, i2)) == null || !buttonContent.equals(str)) ? false : true;
    }

    public static boolean checkButtonContentColor(ButtonMessage buttonMessage, ViewState viewState, int i, int i2) {
        HashMap<Integer, Integer> buttonContentColors = buttonMessage.getButtonContentColors();
        Integer num = buttonContentColors != null ? buttonContentColors.get(Integer.valueOf(i)) : null;
        if (num == null) {
            return false;
        }
        return num.intValue() == MessageUtils.getButtonContentColor(viewState, i2);
    }

    public static boolean checkButtonImage(ButtonMessage buttonMessage, ViewState viewState, int i, int i2) {
        HashMap<Integer, byte[]> imageButtonContents = buttonMessage.getImageButtonContents();
        byte[] bArr = imageButtonContents != null ? imageButtonContents.get(Integer.valueOf(i)) : null;
        if (bArr == null) {
            return false;
        }
        return Arrays.equals(bArr, MessageUtils.getButtonImage(viewState, i2));
    }

    public Map<ViewState, MessageStub> getMessageMap() {
        return this.mMessageMap;
    }
}
