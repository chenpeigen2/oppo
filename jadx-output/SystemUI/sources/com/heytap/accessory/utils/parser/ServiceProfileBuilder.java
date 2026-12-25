package com.heytap.accessory.utils.parser;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.heytap.accessory.bean.ServiceProfile;
import com.heytap.accessory.logging.SdkLog;
import com.heytap.accessory.utils.ResourceParserException;
import com.oplus.systemui.qs.slider.detail.data.EarphoneController;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ServiceProfileBuilder {
    public static final String[] b = {"ANY", "ONE_ACCESSORY", "ONE_PEERAGENT"};
    public ServiceProfile a;

    public static void a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            SdkLog.w("ServiceProfileBuilder", "Invalid attribute :" + str + " value:" + str2);
        }
    }

    public static boolean isEnd(XmlPullParser xmlPullParser) {
        return "provider".equals(xmlPullParser.getName()) || "consumer".equals(xmlPullParser.getName());
    }

    public final void b(XmlPullParser xmlPullParser) throws ResourceParserException, NumberFormatException {
        int i;
        int i2;
        int i3;
        String attributeValue = xmlPullParser.getAttributeValue(null, "impl");
        a("impl", attributeValue);
        this.a.setServiceImpl(attributeValue);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, EarphoneController.COLUMN_NAME);
        a("profile/name", attributeValue2);
        this.a.setName(attributeValue2);
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "urn");
        String strSubstring = attributeValue3.substring(0, attributeValue3.lastIndexOf(UserA11yQsShortcutsRepository.SETTING_SEPARATOR));
        a("profile/id", strSubstring);
        this.a.setId(strSubstring);
        String strSubstring2 = attributeValue3.substring(attributeValue3.lastIndexOf(UserA11yQsShortcutsRepository.SETTING_SEPARATOR) + 1);
        a("profile/version", strSubstring2);
        this.a.setVersion(strSubstring2);
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "limit");
        if (attributeValue4 == null) {
            i = 0;
        } else {
            String[] strArr = b;
            if (strArr[1].equalsIgnoreCase(attributeValue4)) {
                i = 1;
            } else {
                i = 2;
                if (!strArr[2].equalsIgnoreCase(attributeValue4)) {
                    if (!strArr[0].equalsIgnoreCase(attributeValue4)) {
                        throw new ResourceParserException("Invalid XML attributeserviceProfile / serviceLimit value:".concat(attributeValue4));
                    }
                    i = 0;
                }
            }
        }
        this.a.setServiceLimit(i);
        String attributeValue5 = xmlPullParser.getAttributeValue(null, "timeout");
        if (attributeValue5 == null) {
            i2 = 0;
        } else {
            try {
                i2 = Integer.parseInt(attributeValue5);
                if (i2 < 0) {
                    SdkLog.w("ServiceProfileBuilder", "Negetive service timeout:" + attributeValue5 + " initializing timeout to 0");
                    i2 = 0;
                }
            } catch (NumberFormatException unused) {
                throw new ResourceParserException("Invalid XML attributeserviceProfile / serviceTimeout value:".concat(attributeValue5));
            }
        }
        this.a.setServiceTimeout(i2);
        String attributeValue6 = xmlPullParser.getAttributeValue(null, "connectionType");
        a("transport/type", attributeValue6);
        int i4 = 0;
        for (String str : attributeValue6.split("\\|")) {
            if ("BLE".equalsIgnoreCase(str)) {
                i4 |= 4;
            }
            if ("BT".equalsIgnoreCase(str)) {
                i4 |= 2;
            }
            if ("WIFI".equalsIgnoreCase(str)) {
                i4 |= 9;
            }
            if ("ALL".equalsIgnoreCase(str)) {
                i4 = 255;
            }
        }
        this.a.setTransportType(i4);
        String attributeValue7 = xmlPullParser.getAttributeValue(null, "awakenable");
        if (TextUtils.isEmpty(attributeValue7)) {
            i3 = 0;
        } else if ("enable".equalsIgnoreCase(attributeValue7)) {
            i3 = 1;
        } else {
            if (!"disable".equalsIgnoreCase(attributeValue7)) {
                throw new ResourceParserException(FileProvider$$ExternalSyntheticOutline0.m("Invalid XML attribute profile / awakenable value:", attributeValue7));
            }
            i3 = 0;
        }
        this.a.setAwakenable(i3);
        String attributeValue8 = xmlPullParser.getAttributeValue(null, "features");
        if (attributeValue8 != null) {
            for (String str2 : attributeValue8.split("\\|")) {
                if (str2.equalsIgnoreCase("MSGEXPY")) {
                    this.a.setIsMexSupported(1);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void parse(org.xmlpull.v1.XmlPullParser r9) throws com.heytap.accessory.utils.ResourceParserException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.accessory.utils.parser.ServiceProfileBuilder.parse(org.xmlpull.v1.XmlPullParser):void");
    }
}
