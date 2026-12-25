package com.heytap.accessory.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import com.heytap.accessory.logging.SdkLog;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class XmlReader {
    public static String getMetaDataLocation(Context context, String str, String str2) {
        Bundle bundle;
        String strM = CarZone$$ExternalSyntheticOutline0.m("Unable to fetch metadata: ", str2, ", did you forget to add ", str2, " in manifest?");
        try {
            bundle = context.getApplicationContext().getPackageManager().getApplicationInfo(str, 128).metaData;
        } catch (PackageManager.NameNotFoundException unused) {
            SdkLog.e("XmlReader", strM);
            bundle = null;
        }
        if (bundle == null) {
            SdkLog.e("XmlReader", strM);
            return null;
        }
        String string = bundle.getString(str2, null);
        if (string == null) {
            SdkLog.e("XmlReader", "No meta data found with key: " + str2 + " in " + str);
        }
        return string;
    }

    public static synchronized byte[] preProcessXml(XmlPullParser xmlPullParser) {
        StringBuilder sb;
        try {
            sb = new StringBuilder();
            try {
                int eventType = xmlPullParser.getEventType();
                while (eventType != 1) {
                    if (eventType != 0) {
                        if (eventType == 2) {
                            sb.append("<" + xmlPullParser.getName().trim() + " ");
                            int attributeCount = xmlPullParser.getAttributeCount();
                            if (attributeCount > 0) {
                                for (int i = 0; i < attributeCount; i++) {
                                    sb.append(xmlPullParser.getAttributeName(i).trim() + "=\"" + xmlPullParser.getAttributeValue(i).trim() + "\"");
                                }
                            }
                            sb.append(">");
                        } else if (eventType == 3) {
                            sb.append("</" + xmlPullParser.getName() + ">");
                        } else if (eventType == 4) {
                            sb.append(xmlPullParser.getText().trim());
                        }
                    }
                    if (sb.length() >= 65529) {
                        throw new ResourceParserException("Accessory Service XML is too long! Services XML cannot be more than 64k in size");
                    }
                    eventType = xmlPullParser.next();
                }
            } catch (IOException | XmlPullParserException e) {
                throw new ResourceParserException(e);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sb.toString().getBytes(SdkConfig.getStringEncoding());
    }

    public static synchronized byte[] readResOrAssertXml(Context context, String str, String str2) {
        byte[] bArrPreProcessXml;
        if (!str2.startsWith("/res")) {
            if (!str2.startsWith("/assets/")) {
                throw new ResourceParserException("Endpoint profile xml must be in /res or /assets directory.");
            }
            SdkLog.d("XmlReader", "Fetching xml from /assets");
            try {
                InputStream inputStreamOpen = context.getAssets().open(str2.substring(8));
                try {
                    XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
                    xmlPullParserFactoryNewInstance.setNamespaceAware(true);
                    XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
                    xmlPullParserNewPullParser.setInput(inputStreamOpen, SdkConfig.getStringEncoding());
                    byte[] bArrPreProcessXml2 = preProcessXml(xmlPullParserNewPullParser);
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    bArrPreProcessXml = bArrPreProcessXml2;
                    return bArrPreProcessXml;
                } catch (Throwable th) {
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (IOException | XmlPullParserException e) {
                throw new ResourceParserException("Parsing Accessory service configuration failed from:".concat(str2), e);
            }
        }
        String strSubstring = str2.substring(str2.lastIndexOf(File.separator) + 1, str2.lastIndexOf("."));
        SdkLog.d("XmlReader", "Fetching xml from /res/xml/".concat(strSubstring));
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(str);
                int identifier = resourcesForApplication.getIdentifier(strSubstring, "xml", str);
                if (identifier == 0) {
                    SdkLog.w("XmlReader", "invalid id 0,return");
                    return null;
                }
                XmlResourceParser xml = resourcesForApplication.getXml(identifier);
                bArrPreProcessXml = preProcessXml(xml);
                xml.close();
                return bArrPreProcessXml;
            } catch (Throwable th3) {
                if (0 != 0) {
                    xmlResourceParser.close();
                }
                throw th3;
            }
        } catch (Resources.NotFoundException e2) {
            throw new ResourceParserException("configuration XML file not found at:" + str2 + ", pkg:" + str, e2);
        } catch (Exception e3) {
            throw new ResourceParserException("configuration XML file parse failed:" + str2 + ", pkg:" + str, e3);
        }
    }
}
