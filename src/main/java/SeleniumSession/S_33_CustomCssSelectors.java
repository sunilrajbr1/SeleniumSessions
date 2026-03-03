package SeleniumSession;

import org.openqa.selenium.By;

public class S_33_CustomCssSelectors {
    public static void main(String[] args){
        //CSS: Cascaded Style Sheet

        //cssSelector: is a loctor

        By.cssSelector("#input-email");

        //1. id
            // #id
                // #input-email
            //tag#id
                //input#input-email

        //2. class:
            // .className
                //.form-control
            // tag.className
                //input.form-control
            // multiple class: c1.c2.c3....cn
                // .form-control.private-form__control.login-email
            // multiple classes with tagname
                // input.form-control.private-form__control.login-email

        //3. id and class:
            // #id.class
            // #username.login-email

            // .class#id
                // .login-email#username

            // with tagname, class and id
                // input.login-email#username

        //4. formula in cssSelector for any attribute
                // tagname[attr='value']
                // input[name='email']
                // input[id='input-email']

        //5. Difference between cssselector and xpath in syntax wise:
                // input[id='input-email']  => No double slash, and no "@" in cssselector
                //input[@id='input-email']  => xpath

                //text() function in cssselecor is not there in css unlike in xpath. Major Drawback
                //ends-with function is available in cssSelector but not in xpath.
                // child to parent => NA => ---backward traversing is not allowed in CSS

        //6. cssselector with multiple attributes:
                // input[id='input-email']#input-email
                // input#input-email[name='email']
                // input#input-email[name='email'].form-control

                // tagname[attr1='value'][attr2='value'][attr3='value']
                    // input[name='email'][placeholder='E-Mail-Address'][type='text']
                    // input[name='email'][placeholder='E-Mail-Address'][type='text']#input-email

        //7. contains:
                // tag[attr *= 'value']
                    // input[placeholder *= 'E-Mail']
                    // input[placeholder *= 'Address']

        //8. starts-with:
                // tag[attr ^= 'value']
                    // input[placeholder ^= 'E-Mail']

        //9. ends-with:
                // tag[attr ^= 'value']
                    // input[placeholder $= 'E-Mail']

        //10. parent to child:
                // parenttag childtag : indirect child elements.
                    // form#hs-login input#username

                // parent > childtag: direct child elements
                    // form#hs-login > div      => it gives 8 elements
                    // form#hs-login div        => 23 elements found.

        //11. child to parent => NA => ---backward traversing is not allowed in CSS

        //.
        //.
        //.
        //.

        //Difference between xpath and cssSelector
            //                          xpath           cssSelector
            //  Syntax                  complex         easy
            //  performance             good            good
            //  text()                  yes             no
            //  Sibling                 yes             limited (only forward)
            //  child to parent         yes             no
            //  child to ancestors      yes             no
            //  index                   yes             yes(+1)
            //  not:                    yes             yes
            //  comma/uninon            no              yes
            //  space                   yes             no
            //  SVG                     yes             no
            //  SHADOW DOM              yes             no
            //  ends-with               no              yes



    }
}
