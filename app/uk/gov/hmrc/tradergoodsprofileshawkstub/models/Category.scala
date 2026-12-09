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

enum Category(val value: Int, val name: String) {
  case Excluded extends Category(1, "Excluded")
  case Controlled extends Category(2, "Controlled")
  case Standard extends Category(3, "Standard")
}

object Category {

  implicit val format: Format[Category] = Format(
    Reads {
      case JsNumber(value) if value.isValidInt =>
        values.find(_.value == value.toInt) match {
          case Some(category) => JsSuccess(category)
          case None           => JsError("error.expected.validenumvalue")
        }
      case _                                   => JsError("error.expected.enumnumber")
    },
    Writes(category => JsNumber(category.value))
  )
}
