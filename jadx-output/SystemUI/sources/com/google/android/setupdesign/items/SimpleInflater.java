package com.google.android.setupdesign.items;

import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import com.android.systemui.recordissue.IssueRecordingState;
import com.google.android.setupdesign.items.ItemInflater;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class SimpleInflater {
    public Resources resources;

    public final Object createItemFromTag(String str, AttributeSet attributeSet) {
        try {
            return onCreateItem(str, attributeSet);
        } catch (InflateException e) {
            throw e;
        } catch (Exception e2) {
            throw new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str, e2);
        }
    }

    public Resources getResources() {
        return this.resources;
    }

    public final Object inflate(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            try {
                next = xmlPullParser.next();
                if (next == 2) {
                    break;
                }
            } catch (IOException e) {
                throw new InflateException(xmlPullParser.getPositionDescription() + IssueRecordingState.TAG_TITLE_DELIMITER + e.getMessage(), e);
            } catch (XmlPullParserException e2) {
                throw new InflateException(e2.getMessage(), e2);
            }
        } while (next != 1);
        if (next == 2) {
            Object objCreateItemFromTag = createItemFromTag(xmlPullParser.getName(), attributeSetAsAttributeSet);
            rInflate(xmlPullParser, objCreateItemFromTag, attributeSetAsAttributeSet);
            return objCreateItemFromTag;
        }
        throw new InflateException(xmlPullParser.getPositionDescription() + ": No start tag found!");
    }

    public abstract Object onCreateItem(String str, AttributeSet attributeSet);

    public final void rInflate(XmlPullParser xmlPullParser, Object obj, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                return;
            }
            if (next == 2) {
                Object objCreateItemFromTag = createItemFromTag(xmlPullParser.getName(), attributeSet);
                ItemHierarchy itemHierarchy = (ItemHierarchy) obj;
                ItemHierarchy itemHierarchy2 = (ItemHierarchy) objCreateItemFromTag;
                if (!(itemHierarchy instanceof ItemInflater.ItemParent)) {
                    Gson$$ExternalSyntheticBUOutline0.m(itemHierarchy, "Cannot add child item to ");
                    return;
                } else {
                    ((ItemInflater.ItemParent) itemHierarchy).addChild(itemHierarchy2);
                    rInflate(xmlPullParser, objCreateItemFromTag, attributeSet);
                }
            }
        }
    }
}
