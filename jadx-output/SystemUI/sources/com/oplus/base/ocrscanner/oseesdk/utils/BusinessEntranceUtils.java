package com.oplus.base.ocrscanner.oseesdk.utils;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.doze.DozeLogger$$ExternalSyntheticOutline0;
import com.oplus.base.ocrscanner.oseesdk.R;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BusinessEntranceUtils {
    public static final BusinessEntranceUtils INSTANCE = new BusinessEntranceUtils();
    private static final String STRING_ITEM = "item";
    private static final String STRING_META = "meta";
    private static final String STRING_NAME = "name";
    private static final String TAG = "BusinessEntranceManger_";

    private BusinessEntranceUtils() {
    }

    public static final boolean getMetaBoolean(Context context, String str, boolean z) throws XmlPullParserException, Resources.NotFoundException, IOException {
        LogHelper logHelper = LogHelper.INSTANCE;
        BusinessEntranceUtils businessEntranceUtils = INSTANCE;
        logHelper.i(TAG, DozeLogger$$ExternalSyntheticOutline0.m("xmlId=", ", attrName=", str, businessEntranceUtils.getXmlId() == null), "getMetaBoolean");
        Integer xmlId = businessEntranceUtils.getXmlId();
        if (xmlId == null) {
            return false;
        }
        XmlResourceParser xml = context.getResources().getXml(xmlId.intValue());
        for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
            if (eventType == 2 && Intrinsics.areEqual(xml.getName(), STRING_META)) {
                return xml.getAttributeBooleanValue(null, str, z);
            }
        }
        return z;
    }

    public static /* synthetic */ boolean getMetaBoolean$default(Context context, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return getMetaBoolean(context, str, z);
    }

    public static final int getMetaDataInt(Context context, String str, int i) throws XmlPullParserException, Resources.NotFoundException, IOException {
        Integer intOrNull;
        LogHelper logHelper = LogHelper.INSTANCE;
        BusinessEntranceUtils businessEntranceUtils = INSTANCE;
        logHelper.i(TAG, DozeLogger$$ExternalSyntheticOutline0.m("xmlId=", ", attrName=", str, businessEntranceUtils.getXmlId() == null), "getMetaInt");
        Integer xmlId = businessEntranceUtils.getXmlId();
        if (xmlId != null) {
            XmlResourceParser xml = context.getResources().getXml(xmlId.intValue());
            int eventType = xml.getEventType();
            while (true) {
                if (eventType == 1) {
                    break;
                }
                if (eventType == 2 && Intrinsics.areEqual(xml.getName(), STRING_META)) {
                    String attributeValue = xml.getAttributeValue(null, str);
                    if (attributeValue != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(attributeValue)) != null) {
                        return intOrNull.intValue();
                    }
                } else {
                    eventType = xml.next();
                }
            }
        }
        return i;
    }

    public static /* synthetic */ int getMetaDataInt$default(Context context, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = -1;
        }
        return getMetaDataInt(context, str, i);
    }

    private final Integer getXmlId() {
        boolean zIsExport = PkgUtils.isExport();
        boolean zIsLight = PkgUtils.isLight();
        boolean zIsHighLight = PkgUtils.isHighLight();
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("isExport:", ", isLight:", ", isHighLight:", zIsExport, zIsLight);
        sbM.append(zIsHighLight);
        LogHelper.i$default(logHelper, TAG, sbM.toString(), null, 4, null);
        if (!zIsExport && !zIsLight && !zIsHighLight) {
            return Integer.valueOf(R.xml.domestic_full);
        }
        if (zIsExport && !zIsLight && !zIsHighLight) {
            return Integer.valueOf(R.xml.export_full);
        }
        if (!zIsExport && zIsLight && !zIsHighLight) {
            return Integer.valueOf(R.xml.domestic_light);
        }
        if (zIsExport && zIsLight && !zIsHighLight) {
            return Integer.valueOf(R.xml.export_light);
        }
        if (!zIsExport && !zIsLight && zIsHighLight) {
            return Integer.valueOf(R.xml.domestic_high_light);
        }
        if (zIsExport && !zIsLight && zIsHighLight) {
            return Integer.valueOf(R.xml.export_high_light);
        }
        return null;
    }

    public static final boolean hasAction(Context context, String str) throws XmlPullParserException, Resources.NotFoundException, IOException {
        LogHelper logHelper = LogHelper.INSTANCE;
        BusinessEntranceUtils businessEntranceUtils = INSTANCE;
        logHelper.i(TAG, DozeLogger$$ExternalSyntheticOutline0.m("xmlId=", ", targetAction=", str, businessEntranceUtils.getXmlId() == null), "hasAction");
        Integer xmlId = businessEntranceUtils.getXmlId();
        if (xmlId != null) {
            XmlResourceParser xml = context.getResources().getXml(xmlId.intValue());
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2 && Intrinsics.areEqual(xml.getName(), "item") && Intrinsics.areEqual(xml.getAttributeValue(null, "name"), str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean hasMetaData(Context context, String str) throws XmlPullParserException, Resources.NotFoundException, IOException {
        LogHelper logHelper = LogHelper.INSTANCE;
        BusinessEntranceUtils businessEntranceUtils = INSTANCE;
        logHelper.i(TAG, DozeLogger$$ExternalSyntheticOutline0.m("xmlId=", ", attrName=", str, businessEntranceUtils.getXmlId() == null), "hasMetaAttribute");
        Integer xmlId = businessEntranceUtils.getXmlId();
        if (xmlId != null) {
            XmlResourceParser xml = context.getResources().getXml(xmlId.intValue());
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2 && Intrinsics.areEqual(xml.getName(), STRING_META)) {
                    return xml.getAttributeValue(null, str) != null;
                }
            }
        }
        return false;
    }
}
