package com.android.wm.shell.bubbles.storage;

import android.util.SparseArray;
import android.util.Xml;
import com.android.internal.util.FastXmlSerializer;
import com.android.internal.util.XmlUtils;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubbleXmlHelperKt {
    private static final String ATTR_DESIRED_HEIGHT = "h";
    private static final String ATTR_DESIRED_HEIGHT_RES_ID = "hid";
    private static final String ATTR_DISMISSABLE = "d";
    private static final String ATTR_KEY = "key";
    private static final String ATTR_LOCUS = "l";
    private static final String ATTR_PACKAGE = "pkg";
    private static final String ATTR_SHORTCUT_ID = "sid";
    private static final String ATTR_TASK_ID = "tid";
    private static final String ATTR_TITLE = "t";
    private static final String ATTR_USER_ID = "uid";
    private static final String ATTR_VERSION = "v";
    private static final int CURRENT_VERSION = 2;
    private static final String TAG_BUBBLE = "bb";
    private static final String TAG_BUBBLES = "bs";

    private static final String getAttributeWithName(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (Intrinsics.areEqual(xmlPullParser.getAttributeName(i), str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    public static final SparseArray<List<BubbleEntity>> readXml(InputStream inputStream) throws XmlPullParserException, NumberFormatException, IOException {
        SparseArray<List<BubbleEntity>> sparseArray = new SparseArray<>();
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        xmlPullParserNewPullParser.setInput(inputStream, StandardCharsets.UTF_8.name());
        XmlUtils.beginDocument(xmlPullParserNewPullParser, TAG_BUBBLES);
        int depth = xmlPullParserNewPullParser.getDepth();
        String attributeWithName = getAttributeWithName(xmlPullParserNewPullParser, ATTR_VERSION);
        if (attributeWithName != null) {
            int i = Integer.parseInt(attributeWithName);
            if (i == 1) {
                int depth2 = xmlPullParserNewPullParser.getDepth();
                ArrayList arrayList = new ArrayList();
                while (XmlUtils.nextElementWithin(xmlPullParserNewPullParser, depth2)) {
                    BubbleEntity xmlEntry = readXmlEntry(xmlPullParserNewPullParser);
                    if (xmlEntry != null && xmlEntry.getUserId() == 0) {
                        arrayList.add(xmlEntry);
                    }
                }
                if (!arrayList.isEmpty()) {
                    sparseArray.put(0, CollectionsKt___CollectionsKt.toList(arrayList));
                }
            } else if (i == 2) {
                while (XmlUtils.nextElementWithin(xmlPullParserNewPullParser, depth)) {
                    String attributeWithName2 = getAttributeWithName(xmlPullParserNewPullParser, "uid");
                    if (attributeWithName2 != null) {
                        int depth3 = xmlPullParserNewPullParser.getDepth();
                        ArrayList arrayList2 = new ArrayList();
                        while (XmlUtils.nextElementWithin(xmlPullParserNewPullParser, depth3)) {
                            BubbleEntity xmlEntry2 = readXmlEntry(xmlPullParserNewPullParser);
                            if (xmlEntry2 != null) {
                                arrayList2.add(xmlEntry2);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            sparseArray.put(Integer.parseInt(attributeWithName2), CollectionsKt___CollectionsKt.toList(arrayList2));
                        }
                    }
                }
            }
        }
        return sparseArray;
    }

    private static final BubbleEntity readXmlEntry(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException, NumberFormatException {
        String attributeWithName;
        String attributeWithName2;
        String attributeWithName3;
        while (xmlPullParser.getEventType() != 2) {
            xmlPullParser.next();
        }
        String attributeWithName4 = getAttributeWithName(xmlPullParser, "uid");
        if (attributeWithName4 != null) {
            int i = Integer.parseInt(attributeWithName4);
            String attributeWithName5 = getAttributeWithName(xmlPullParser, "pkg");
            if (attributeWithName5 != null && (attributeWithName = getAttributeWithName(xmlPullParser, ATTR_SHORTCUT_ID)) != null && (attributeWithName2 = getAttributeWithName(xmlPullParser, "key")) != null && (attributeWithName3 = getAttributeWithName(xmlPullParser, ATTR_DESIRED_HEIGHT)) != null) {
                int i2 = Integer.parseInt(attributeWithName3);
                String attributeWithName6 = getAttributeWithName(xmlPullParser, ATTR_DESIRED_HEIGHT_RES_ID);
                if (attributeWithName6 != null) {
                    int i3 = Integer.parseInt(attributeWithName6);
                    String attributeWithName7 = getAttributeWithName(xmlPullParser, "t");
                    String attributeWithName8 = getAttributeWithName(xmlPullParser, ATTR_TASK_ID);
                    int i4 = attributeWithName8 != null ? Integer.parseInt(attributeWithName8) : -1;
                    String attributeWithName9 = getAttributeWithName(xmlPullParser, ATTR_LOCUS);
                    String attributeWithName10 = getAttributeWithName(xmlPullParser, "d");
                    return new BubbleEntity(i, attributeWithName5, attributeWithName, attributeWithName2, i2, i3, attributeWithName7, i4, attributeWithName9, attributeWithName10 != null ? Boolean.parseBoolean(attributeWithName10) : false);
                }
            }
        }
        return null;
    }

    public static final void writeXml(OutputStream outputStream, SparseArray<List<BubbleEntity>> sparseArray) throws IllegalStateException, IOException, IllegalArgumentException {
        FastXmlSerializer fastXmlSerializer = new FastXmlSerializer();
        fastXmlSerializer.setOutput(outputStream, StandardCharsets.UTF_8.name());
        fastXmlSerializer.startDocument(null, Boolean.TRUE);
        fastXmlSerializer.startTag(null, TAG_BUBBLES);
        fastXmlSerializer.attribute(null, ATTR_VERSION, "2");
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            List<BubbleEntity> listValueAt = sparseArray.valueAt(i);
            fastXmlSerializer.startTag(null, TAG_BUBBLES);
            fastXmlSerializer.attribute(null, "uid", String.valueOf(iKeyAt));
            listValueAt.getClass();
            Iterator<T> it = listValueAt.iterator();
            while (it.hasNext()) {
                writeXmlEntry(fastXmlSerializer, (BubbleEntity) it.next());
            }
            fastXmlSerializer.endTag(null, TAG_BUBBLES);
        }
        fastXmlSerializer.endTag(null, TAG_BUBBLES);
        fastXmlSerializer.endDocument();
    }

    private static final void writeXmlEntry(XmlSerializer xmlSerializer, BubbleEntity bubbleEntity) throws IllegalStateException, IOException, IllegalArgumentException {
        try {
            xmlSerializer.startTag(null, TAG_BUBBLE);
            xmlSerializer.attribute(null, "uid", String.valueOf(bubbleEntity.getUserId()));
            xmlSerializer.attribute(null, "pkg", bubbleEntity.getPackageName());
            xmlSerializer.attribute(null, ATTR_SHORTCUT_ID, bubbleEntity.getShortcutId());
            xmlSerializer.attribute(null, "key", bubbleEntity.getKey());
            xmlSerializer.attribute(null, ATTR_DESIRED_HEIGHT, String.valueOf(bubbleEntity.getDesiredHeight()));
            xmlSerializer.attribute(null, ATTR_DESIRED_HEIGHT_RES_ID, String.valueOf(bubbleEntity.getDesiredHeightResId()));
            String title = bubbleEntity.getTitle();
            if (title != null) {
                xmlSerializer.attribute(null, "t", title);
            }
            xmlSerializer.attribute(null, ATTR_TASK_ID, String.valueOf(bubbleEntity.getTaskId()));
            String locus = bubbleEntity.getLocus();
            if (locus != null) {
                xmlSerializer.attribute(null, ATTR_LOCUS, locus);
            }
            xmlSerializer.attribute(null, "d", String.valueOf(bubbleEntity.isDismissable()));
            xmlSerializer.endTag(null, TAG_BUBBLE);
        } catch (IOException e) {
            Status$$ExternalSyntheticBUOutline0.m(e);
        }
    }
}
