package com.secuconnect.client.model;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * SecupayPayoutDocuments
 */
public class SecupayPayoutDocuments {
  @SerializedName("url")
  protected String url = null;

  @SerializedName("type")
  protected String type = null;

  @SerializedName("document_type")
  protected String documentType = null;

  public SecupayPayoutDocuments url(String url) {
    this.url = url;
    return this;
  }

   /**
   * URL of the document
   * @return url
  **/
  public String getUrl() {
    return url;
  }

  public void setUrl(String url) {
    this.url = url;
  }

  public SecupayPayoutDocuments type(String type) {
    this.type = type;
    return this;
  }

   /**
   * Datatype of the document, f.e. pdf
   * @return type
  **/
  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public SecupayPayoutDocuments documentType(String documentType) {
    this.documentType = documentType;
    return this;
  }

   /**
   * Description of the document type
   * @return documentType
  **/
  public String getDocumentType() {
    return documentType;
  }

  public void setDocumentType(String documentType) {
    this.documentType = documentType;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecupayPayoutDocuments secupayPayoutDocuments = (SecupayPayoutDocuments) o;
    return Objects.equals(this.url, secupayPayoutDocuments.url) &&
        Objects.equals(this.type, secupayPayoutDocuments.type) &&
        Objects.equals(this.documentType, secupayPayoutDocuments.documentType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(url, type, documentType);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecupayPayoutDocuments {\n");
    sb.append("    url: ").append(toIndentedString(url)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    documentType: ").append(toIndentedString(documentType)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

