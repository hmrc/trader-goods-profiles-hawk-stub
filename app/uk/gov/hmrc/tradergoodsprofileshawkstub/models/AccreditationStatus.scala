/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.tradergoodsprofileshawkstub.models

import play.api.libs.json._

enum AccreditationStatus(val value: String) {
  case NotRequested extends AccreditationStatus("Not Requested")
  case Requested extends AccreditationStatus("Requested")
  case InProgress extends AccreditationStatus("In progress")
  case InformationRequested extends AccreditationStatus("Information Requested")
  case Withdrawn extends AccreditationStatus("Withdrawn")
  case Approved extends AccreditationStatus("Approved")
  case Rejected extends AccreditationStatus("Rejected")
}

object AccreditationStatus {

  implicit val format: Format[AccreditationStatus] = Format(
    Reads {
      case JsString(value) =>
        values.find(_.value == value) match {
          case Some(status) => JsSuccess(status)
          case None         => JsError("error.expected.validenumvalue")
        }
      case _               => JsError("error.expected.enumstring")
    },
    Writes(status => JsString(status.value))
  )
}
